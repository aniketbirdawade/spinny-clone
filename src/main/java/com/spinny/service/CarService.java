package com.spinny.service;

import com.spinny.dto.CarDto;
import com.spinny.entity.Car.CarStatus;
import com.spinny.entity.Car.FuelType;

import java.util.List;

public interface CarService {

    // Create new car
    CarDto createCar(CarDto carDto);

    // Get car by id
    CarDto getCarById(Long id);

    // Get all cars
    List<CarDto> getAllCars();

    // Update car
    CarDto updateCar(Long id, CarDto carDto);

    // Delete car
    void deleteCar(Long id);

    // Get cars by brand
    List<CarDto> getCarsByBrand(String brand);

    // Get cars by city
    List<CarDto> getCarsByCity(String city);

    // Get cars by fuel type
    List<CarDto> getCarsByFuelType(FuelType fuelType);

    // Get cars by status
    List<CarDto> getCarsByStatus(CarStatus carStatus);

    // Get cars by price range
    List<CarDto> getCarsByPriceRange(double minPrice, double maxPrice);

    // Get cars by user
    List<CarDto> getCarsByUserId(Long userId);

}