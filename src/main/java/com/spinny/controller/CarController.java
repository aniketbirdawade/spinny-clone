package com.spinny.controller;

import com.spinny.dto.CarDto;
import com.spinny.entity.Car.CarStatus;
import com.spinny.entity.Car.FuelType;
import com.spinny.service.CarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarService carService;

    // ─── Constructor Injection ────────────────────
    public CarController(CarService carService) {
        this.carService = carService;
    }

    // ─── Create Car ───────────────────────────────
    // POST http://localhost:8080/api/cars
    @PostMapping
    public ResponseEntity<CarDto> createCar(@RequestBody CarDto carDto) {
        CarDto savedCar = carService.createCar(carDto);
        return new ResponseEntity<>(savedCar, HttpStatus.CREATED);
    }

    // ─── Get Car By Id ────────────────────────────
    // GET http://localhost:8080/api/cars/1
    @GetMapping("/{id}")
    public ResponseEntity<CarDto> getCarById(@PathVariable Long id) {
        CarDto carDto = carService.getCarById(id);
        return new ResponseEntity<>(carDto, HttpStatus.OK);
    }

    // ─── Get All Cars ─────────────────────────────
    // GET http://localhost:8080/api/cars
    @GetMapping
    public ResponseEntity<List<CarDto>> getAllCars() {
        List<CarDto> cars = carService.getAllCars();
        return new ResponseEntity<>(cars, HttpStatus.OK);
    }

    // ─── Update Car ───────────────────────────────
    // PUT http://localhost:8080/api/cars/1
    @PutMapping("/{id}")
    public ResponseEntity<CarDto> updateCar(@PathVariable Long id,
                                             @RequestBody CarDto carDto) {
        CarDto updatedCar = carService.updateCar(id, carDto);
        return new ResponseEntity<>(updatedCar, HttpStatus.OK);
    }

    // ─── Delete Car ───────────────────────────────
    // DELETE http://localhost:8080/api/cars/1
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCar(@PathVariable Long id) {
        carService.deleteCar(id);
        return new ResponseEntity<>("Car deleted successfully", HttpStatus.OK);
    }

    // ─── Get Cars By Brand ────────────────────────
    // GET http://localhost:8080/api/cars/brand/Maruti
    @GetMapping("/brand/{brand}")
    public ResponseEntity<List<CarDto>> getCarsByBrand(@PathVariable String brand) {
        List<CarDto> cars = carService.getCarsByBrand(brand);
        return new ResponseEntity<>(cars, HttpStatus.OK);
    }

    // ─── Get Cars By City ─────────────────────────
    // GET http://localhost:8080/api/cars/city/Pune
    @GetMapping("/city/{city}")
    public ResponseEntity<List<CarDto>> getCarsByCity(@PathVariable String city) {
        List<CarDto> cars = carService.getCarsByCity(city);
        return new ResponseEntity<>(cars, HttpStatus.OK);
    }

    // ─── Get Cars By Fuel Type ────────────────────
    // GET http://localhost:8080/api/cars/fuel/PETROL
    @GetMapping("/fuel/{fuelType}")
    public ResponseEntity<List<CarDto>> getCarsByFuelType(
            @PathVariable FuelType fuelType) {
        List<CarDto> cars = carService.getCarsByFuelType(fuelType);
        return new ResponseEntity<>(cars, HttpStatus.OK);
    }

    // ─── Get Cars By Status ───────────────────────
    // GET http://localhost:8080/api/cars/status/AVAILABLE
    @GetMapping("/status/{carStatus}")
    public ResponseEntity<List<CarDto>> getCarsByStatus(
            @PathVariable CarStatus carStatus) {
        List<CarDto> cars = carService.getCarsByStatus(carStatus);
        return new ResponseEntity<>(cars, HttpStatus.OK);
    }

    // ─── Get Cars By Price Range ──────────────────
    // GET http://localhost:8080/api/cars/price?minPrice=100000&maxPrice=500000
    @GetMapping("/price")
    public ResponseEntity<List<CarDto>> getCarsByPriceRange(
            @RequestParam double minPrice,
            @RequestParam double maxPrice) {
        List<CarDto> cars = carService.getCarsByPriceRange(minPrice, maxPrice);
        return new ResponseEntity<>(cars, HttpStatus.OK);
    }

    // ─── Get Cars By User ─────────────────────────
    // GET http://localhost:8080/api/cars/user/1
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<CarDto>> getCarsByUserId(@PathVariable Long userId) {
        List<CarDto> cars = carService.getCarsByUserId(userId);
        return new ResponseEntity<>(cars, HttpStatus.OK);
    }

}