package com.champsoft.cardatabase.DataAccessLayer;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String brand;
    private String model;
    private String color;
    private String registrationNumber;
    private String vin;
    private int modelYear;
    private double price;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    @JsonBackReference
    private Owner owner;

    public Car() {}

    public Car(String brand, String model, String color, String registrationNumber,
               String vin, int modelYear, double price, Owner owner) {
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.registrationNumber = registrationNumber;
        this.vin = vin;
        this.modelYear = modelYear;
        this.price = price;
        this.owner = owner;
    }
}