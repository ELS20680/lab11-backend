package com.champsoft.cardatabase.DTOs;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CarResponseModel {
    Long id;
    String brand;
    String model;
    String color;
    Integer modelYear;
    String vin;
    String registrationNumber;
    double price;

    OwnerSummary owner;

    public CarResponseModel(Long id, String brand, String model, String color, Integer modelYear,
                            String vin, String registrationNumber, double price, OwnerSummary owner) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.modelYear = modelYear;
        this.vin = vin;
        this.registrationNumber = registrationNumber;
        this.price = price;
        this.owner = owner;
    }
}
