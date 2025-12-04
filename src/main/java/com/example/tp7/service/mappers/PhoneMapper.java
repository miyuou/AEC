package com.example.tp7.service.mappers;



import com.example.tp7.dao.entities.Phone;
import com.example.tp7.service.dto.PhoneDTO;
import com.example.tp7.service.dto.PhoneInput;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class PhoneMapper {
    private final ModelMapper modelMapper = new ModelMapper();

    public PhoneDTO fromPhone(Phone phone) {
        return modelMapper.map(phone, PhoneDTO.class);
    }

    public Phone fromPhoneDTO(PhoneDTO phoneDTO) {
        return modelMapper.map(phoneDTO, Phone.class);
    }

    public Phone fromPhoneInput(PhoneInput phoneInput) {
        return modelMapper.map(phoneInput, Phone.class);
    }

    public PhoneInput toPhoneInput(Phone phone) {
        return modelMapper.map(phone, PhoneInput.class);
    }
}