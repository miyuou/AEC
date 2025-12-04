package com.example.tp7.service.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PhoneDTO {
    private Long id;
    private String model;
    private String color;
    private String IMEI;
    private Double price;
}