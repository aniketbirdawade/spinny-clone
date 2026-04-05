package com.spinny.repository;

import com.spinny.entity.Car;
import com.spinny.entity.Car.CarStatus;
import com.spinny.entity.Car.FuelType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {

    // Find cars by brand
    List<Car> findByBrand(String brand);

    // Find cars by city
    List<Car> findByCity(String city);

    // Find cars by fuel type
    List<Car> findByFuelType(FuelType fuelType);

    // Find cars by status
    List<Car> findByCarStatus(CarStatus carStatus);

    // Find cars by price range
    List<Car> findByPriceBetween(double minPrice, double maxPrice);

    // Find cars by user
    List<Car> findByUserId(Long userId);

    // Find cars by brand and city
    List<Car> findByBrandAndCity(String brand, String city);

}