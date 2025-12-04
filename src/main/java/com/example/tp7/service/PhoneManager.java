package com.example.tp7.service;

import com.example.tp7.service.dto.PhoneDTO;
import com.example.tp7.service.dto.PhoneInput;

public interface PhoneManager {
    PhoneDTO getPhoneById(Long id);
    PhoneDTO getPhoneByIMEI(String imei);
    Iterable<PhoneDTO> getPhones();
    Iterable<PhoneDTO> getPhoneByModel(String model);
    Iterable<PhoneDTO> getPhoneByModelAndPrice(String model, Double price);
    Iterable<PhoneDTO> getPhonesByPriceRange(Double min, Double max);
    PhoneDTO savePhone(PhoneInput phone);
    PhoneDTO updatePhone(Long id, PhoneInput phone);
    PhoneDTO updatePhonePrice(Long id, Double price);
    PhoneDTO deletePhone(Long id);
}