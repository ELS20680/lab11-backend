package com.champsoft.cardatabase.BusinessLayer;

import com.champsoft.cardatabase.DTOs.*;
import com.champsoft.cardatabase.DTOs.CarResponseModel;
import com.champsoft.cardatabase.DataAccessLayer.Car;
import com.champsoft.cardatabase.DataAccessLayer.CarRepository;
import com.champsoft.cardatabase.utilities.InvalidCarDataException;
import org.springframework.stereotype.Service;
import com.champsoft.cardatabase.Mappers.CarMapper;

import java.util.List;
import java.time.Year;


@Service
    public class CarService {
    private final CarMapper carMapper;
    private final CarRepository carRepository;
    private final int currentYear = Year.now().getValue();

    public CarService(CarRepository carRepository, CarMapper carMapper) {
        this.carMapper = carMapper;
        this.carRepository = carRepository;
    }


    public List<CarResponseModel> getCars() {
        List<Car> cars = this.carRepository.findAll();
        return carMapper.toResponseList(cars);
    }

        public CarResponseModel getCarById(Long id) {
            Car car = carRepository.findById(id)
                    .orElseThrow(() -> new InvalidCarDataException("Car with given id not found: " + id));

            return carMapper.toResponse(car);
        }

    public CarResponseModel createCar(CarRequestModel req) {
        if (req.getPrice() < 0)
            throw new InvalidCarDataException("Price cannot be negative.");

        Car car = carMapper.fromRequestModelToCarEntity(req);
        Car saved = carRepository.save(car);
        return carMapper.toResponse(saved);
    }

    public CarResponseModel updateCar(Long id, CarRequestModel req) {
        Car existing = carRepository.findById(id)
                .orElseThrow(() -> new InvalidCarDataException("Car not found with ID: " + id));

        if (req.getPrice() < 0)
            throw new InvalidCarDataException("Price cannot be negative.");

        if (req.getModelYear() < 1900 || req.getModelYear() > currentYear)
            throw new InvalidCarDataException("Model year must be between 1900 and " + currentYear);

        existing.setBrand(req.getBrand());
        existing.setModel(req.getModel());
        existing.setColor(req.getColor());
        existing.setRegistrationNumber(req.getRegistrationNumber());
        existing.setModelYear(req.getModelYear());
        existing.setPrice(req.getPrice());

        Car updated = carRepository.save(existing);
        return carMapper.toResponse(updated);
    }

    public void deleteCar(Long id) {
    this.carRepository.deleteById(id);
    }
}
