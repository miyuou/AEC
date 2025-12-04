package com.example.tp7.dao.repositories;

import com.example.tp7.dao.entities.Phone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PhoneRepository extends JpaRepository<Phone, Long> {
    Phone findByIMEI(String imei);
    List<Phone> findByModel(String model);
    List<Phone> findByModelAndPrice(String model, Double price);
    List<Phone> findByPriceBetween(Double min, Double max);
}