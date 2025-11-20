package com.champsoft.cardatabase.Mappers;

import com.champsoft.cardatabase.DTOs.*;
import com.champsoft.cardatabase.DataAccessLayer.Car;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CarMapper {
    public CarResponseModel toResponse(Car car) {
        OwnerSummary ownerSummary = null;

        // Only map owner if it's not null
        if (car.getOwner() != null) {
            ownerSummary = new OwnerSummary(
                    car.getOwner().getId(),
                    car.getOwner().getFirstName(),
                    car.getOwner().getLastName(),
                    car.getOwner().getEmail(),
                    car.getOwner().getPhone()
            );
        }

        return new CarResponseModel(
                car.getId(),
                car.getBrand(),
                car.getModel(),
                car.getColor(),
                car.getModelYear(),
                car.getVin(),
                car.getRegistrationNumber(),
                car.getPrice(),
                ownerSummary
        );
    }

    public List<CarResponseModel> toResponseList(List<Car> cars) {
        return cars.stream()
                .map(this::toResponse)
                .toList();
    }

    public Car fromRequestModelToCarEntity(CarRequestModel req) {
        Car car = new Car();
        car.setBrand(req.getBrand());
        car.setModel(req.getModel());
        car.setColor(req.getColor());
        car.setModelYear(req.getModelYear());
        car.setVin(req.getVin());
        car.setPrice(req.getPrice());
        return car;
    }
}
