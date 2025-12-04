package com.example.tp7.service;

import com.example.tp7.dao.entities.Phone;
import com.example.tp7.dao.repositories.PhoneRepository;
import com.example.tp7.service.dto.PhoneDTO;
import com.example.tp7.service.dto.PhoneInput;
import com.example.tp7.service.mappers.PhoneMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@AllArgsConstructor
public class PhoneManagerAction implements PhoneManager {
    private final PhoneRepository phoneRepository;
    private final PhoneMapper phoneMapper;

    @Override
    public PhoneDTO getPhoneById(Long id) {
        Phone phone = phoneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Phone not found"));
        return phoneMapper.fromPhone(phone);
    }

    @Override
    public PhoneDTO getPhoneByIMEI(String imei) {
        Phone phone = phoneRepository.findByIMEI(imei);
        if (phone == null) throw new RuntimeException("Phone not found with IMEI: " + imei);
        return phoneMapper.fromPhone(phone);
    }

    @Override
    public Iterable<PhoneDTO> getPhones() {
        return phoneRepository.findAll().stream()
                .map(phoneMapper::fromPhone)
                .collect(Collectors.toList());
    }

    @Override
    public Iterable<PhoneDTO> getPhoneByModel(String model) {
        return phoneRepository.findByModel(model).stream()
                .map(phoneMapper::fromPhone)
                .collect(Collectors.toList());
    }

    @Override
    public Iterable<PhoneDTO> getPhoneByModelAndPrice(String model, Double price) {
        return phoneRepository.findByModelAndPrice(model, price).stream()
                .map(phoneMapper::fromPhone)
                .collect(Collectors.toList());
    }

    @Override
    public Iterable<PhoneDTO> getPhonesByPriceRange(Double min, Double max) {
        return phoneRepository.findByPriceBetween(min, max).stream()
                .map(phoneMapper::fromPhone)
                .collect(Collectors.toList());
    }

    @Override
    public PhoneDTO savePhone(PhoneInput phoneInput) {
        // Vérifier que l'IMEI n'existe pas
        if (phoneRepository.findByIMEI(phoneInput.getIMEI()) != null) {
            throw new RuntimeException("IMEI already exists: " + phoneInput.getIMEI());
        }

        Phone phone = phoneMapper.fromPhoneInput(phoneInput);
        Phone saved = phoneRepository.save(phone);
        return phoneMapper.fromPhone(saved);
    }

    @Override
    public PhoneDTO updatePhone(Long id, PhoneInput phoneInput) {
        Phone existing = phoneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Phone not found"));

        // Vérifier IMEI si changé
        if (!existing.getIMEI().equals(phoneInput.getIMEI())
                && phoneRepository.findByIMEI(phoneInput.getIMEI()) != null) {
            throw new RuntimeException("IMEI already exists: " + phoneInput.getIMEI());
        }

        existing.setModel(phoneInput.getModel());
        existing.setColor(phoneInput.getColor());
        existing.setIMEI(phoneInput.getIMEI());
        existing.setPrice(phoneInput.getPrice());

        Phone updated = phoneRepository.save(existing);
        return phoneMapper.fromPhone(updated);
    }

    @Override
    public PhoneDTO updatePhonePrice(Long id, Double price) {
        Phone existing = phoneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Phone not found"));

        existing.setPrice(price);
        Phone updated = phoneRepository.save(existing);
        return phoneMapper.fromPhone(updated);
    }

    @Override
    public PhoneDTO deletePhone(Long id) {
        Phone existing = phoneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Phone not found"));

        phoneRepository.deleteById(id);
        return phoneMapper.fromPhone(existing);
    }
}