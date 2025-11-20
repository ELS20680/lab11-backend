package com.champsoft.cardatabase.DTOs;

import lombok.*;

@Getter
@Setter
public class CarRequestModel {
    private String brand;
    private String model;
    private String color;
    private Integer modelYear;
    private String vin;
    private String registrationNumber;
    private double price;
    private Long ownerId;
}
