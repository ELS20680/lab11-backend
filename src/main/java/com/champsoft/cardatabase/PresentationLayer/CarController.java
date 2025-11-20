package com.champsoft.cardatabase.PresentationLayer;

import com.champsoft.cardatabase.BusinessLayer.CarService;
import com.champsoft.cardatabase.DTOs.*;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.net.URI;

import java.util.List;

@RestController
@RequestMapping("/cars")
@RequiredArgsConstructor
public class CarController {
    private final CarService carService;
    @GetMapping
    public List<CarResponseModel> getAll() { return carService.getCars(); }
    @GetMapping("/{id}")
    public CarResponseModel getById(@PathVariable Long id) { return carService.getCarById(id); }
    @PostMapping
    public ResponseEntity<CarResponseModel> create(@Valid @RequestBody CarRequestModel req) {
        var created = carService.createCar(req);
        return ResponseEntity
                .created(URI.create("/cars/" + created.getId()))
                .body(created);
    }
    @PutMapping("/{id}")
    public CarResponseModel update(@PathVariable Long id, @Valid @RequestBody CarRequestModel req) {
        return carService.updateCar(id, req);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        carService.deleteCar(id);
    }
}