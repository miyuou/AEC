package com.example.tp7.dao.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "phone")
public class Phone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_Phone;
    private String model;
    private String color;

    @Column(unique = true)
    private String IMEI;

    private Double price;
}