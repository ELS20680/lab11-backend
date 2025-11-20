//Name: Elias Larhdaf
package com.champsoft.cardatabase;

import com.champsoft.cardatabase.DataAccessLayer.Car;
import com.champsoft.cardatabase.DataAccessLayer.CarRepository;
import com.champsoft.cardatabase.DataAccessLayer.Owner;
import com.champsoft.cardatabase.DataAccessLayer.OwnerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;

@SpringBootApplication
public class CardatabaseApplication implements CommandLineRunner {
    private final CarRepository carRepository;
    private final OwnerRepository ownerRepository;

    private static final Logger logger = LoggerFactory.getLogger(CardatabaseApplication.class);


    public CardatabaseApplication(CarRepository CarRepository, OwnerRepository ownerRepository) {
        this.carRepository = CarRepository;
        this.ownerRepository = ownerRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(CardatabaseApplication.class, args);
        logger.info("Application started");
    }

    @Override
    public void run(String... args) throws Exception {
        // Only add data if no owners exist
        if (this.ownerRepository.count() == 0) {
            // Add owner objects and save these to db
            Owner owner1 = new Owner("John", "Johnson", "john@email.com", "1234567890", "john", "pass123");
            Owner owner2 = new Owner("Mary", "Robinson", "mary@email.com", "9876543210", "mary", "pass456");
            ownerRepository.saveAll(Arrays.asList(owner1, owner2));

            // Place your code here
            this.carRepository.save(new Car("Ford", "Mustang", "Red", "ADF-1121", "1FA6P8TH4J5100001", 2023, 59000, owner1));
            this.carRepository.save(new Car("Nissan", "Leaf", "White", "SSJ-3002", "3N1AB7AP4FY200002", 2020, 29000, owner2));
            this.carRepository.save(new Car("Toyota", "Prius", "Silver", "KKO-0212", "JTDKB20U993800003", 2022, 39000, owner2));
            // Fetch all cars and log to console
            for (Car car : this.carRepository.findAll()) {
                logger.info("brand: {}, model: {}",
                        car.getBrand(), car.getModel());
            }
        }
    }
}
