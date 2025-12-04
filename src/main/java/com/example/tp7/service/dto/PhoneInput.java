package com.example.tp7.service.dto;



import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PhoneInput {
    private String model;
    private String color;
    private String IMEI;
    private Double price;
}