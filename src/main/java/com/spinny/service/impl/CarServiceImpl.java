package com.spinny.service.impl;

import com.spinny.dto.CarDto;
import com.spinny.entity.Car;
import com.spinny.entity.Car.CarStatus;
import com.spinny.entity.Car.FuelType;
import com.spinny.entity.Seller;
import com.spinny.entity.User;
import com.spinny.exception.ResourceNotFoundException;
import com.spinny.repository.CarRepository;
import com.spinny.repository.SellerRepository;
import com.spinny.repository.UserRepository;
import com.spinny.service.CarService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {

    private final CarRepository carRepository;
    private final UserRepository userRepository;
    private final SellerRepository sellerRepository;

    // ─── Constructor Injection ────────────────────
    public CarServiceImpl(CarRepository carRepository,
                          UserRepository userRepository,
                          SellerRepository sellerRepository) {
        this.carRepository = carRepository;
        this.userRepository = userRepository;
        this.sellerRepository = sellerRepository;
    }

    // ─── Convert Entity to DTO ────────────────────
    private CarDto convertToDto(Car car) {
        CarDto carDto = new CarDto();
        carDto.setId(car.getId());
        carDto.setBrand(car.getBrand());
        carDto.setModel(car.getModel());
        carDto.setYear(car.getYear());
        carDto.setPrice(car.getPrice());
        carDto.setKilometersDriven(car.getKilometersDriven());
        carDto.setFuelType(car.getFuelType());
        carDto.setTransmissionType(car.getTransmissionType());
        carDto.setCarStatus(car.getCarStatus());
        carDto.setColor(car.getColor());
        carDto.setDescription(car.getDescription());
        carDto.setCity(car.getCity());
        carDto.setUserId(car.getUser().getId());

        // seller is optional so check null
        if (car.getSeller() != null) {
            carDto.setSellerId(car.getSeller().getId());
        }

        return carDto;
    }

    // ─── Convert DTO to Entity ────────────────────
    private Car convertToEntity(CarDto carDto) {
        Car car = new Car();
        car.setId(carDto.getId());
        car.setBrand(carDto.getBrand());
        car.setModel(carDto.getModel());
        car.setYear(carDto.getYear());
        car.setPrice(carDto.getPrice());
        car.setKilometersDriven(carDto.getKilometersDriven());
        car.setFuelType(carDto.getFuelType());
        car.setTransmissionType(carDto.getTransmissionType());
        car.setCarStatus(carDto.getCarStatus());
        car.setColor(carDto.getColor());
        car.setDescription(carDto.getDescription());
        car.setCity(carDto.getCity());

        // ─── Set User ─────────────────────────────
        User user = userRepository.findById(carDto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + carDto.getUserId()));
        car.setUser(user);

        // ─── Set Seller (optional) ─────────────────
        // seller is optional - not every car needs a seller
        if (carDto.getSellerId() != null) {
            Seller seller = sellerRepository.findById(carDto.getSellerId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Seller not found with id: " + carDto.getSellerId()));
            car.setSeller(seller);
        }

        return car;
    }

    // ─── Create Car ───────────────────────────────
    @Override
    public CarDto createCar(CarDto carDto) {
        Car car = convertToEntity(carDto);
        Car savedCar = carRepository.save(car);
        return convertToDto(savedCar);
    }

    // ─── Get Car By Id ────────────────────────────
    @Override
    public CarDto getCarById(Long id) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Car not found with id: " + id));
        return convertToDto(car);
    }

    // ─── Get All Cars ─────────────────────────────
    @Override
    public List<CarDto> getAllCars() {
        List<Car> cars = carRepository.findAll();
        List<CarDto> carDtos = new ArrayList<>();
        for (Car car : cars) {
            carDtos.add(convertToDto(car));
        }
        return carDtos;
    }

    // ─── Update Car ───────────────────────────────
    @Override
    public CarDto updateCar(Long id, CarDto carDto) {
        Car existingCar = carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Car not found with id: " + id));

        existingCar.setBrand(carDto.getBrand());
        existingCar.setModel(carDto.getModel());
        existingCar.setYear(carDto.getYear());
        existingCar.setPrice(carDto.getPrice());
        existingCar.setKilometersDriven(carDto.getKilometersDriven());
        existingCar.setFuelType(carDto.getFuelType());
        existingCar.setTransmissionType(carDto.getTransmissionType());
        existingCar.setCarStatus(carDto.getCarStatus());
        existingCar.setColor(carDto.getColor());
        existingCar.setDescription(carDto.getDescription());
        existingCar.setCity(carDto.getCity());

        // ─── Update Seller (optional) ──────────────
        if (carDto.getSellerId() != null) {
            Seller seller = sellerRepository.findById(carDto.getSellerId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Seller not found with id: " + carDto.getSellerId()));
            existingCar.setSeller(seller);
        }

        Car updatedCar = carRepository.save(existingCar);
        return convertToDto(updatedCar);
    }

    // ─── Delete Car ───────────────────────────────
    @Override
    public void deleteCar(Long id) {
        Car existingCar = carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Car not found with id: " + id));
        carRepository.delete(existingCar);
    }

    // ─── Get Cars By Brand ────────────────────────
    @Override
    public List<CarDto> getCarsByBrand(String brand) {
        List<Car> cars = carRepository.findByBrand(brand);
        List<CarDto> carDtos = new ArrayList<>();
        for (Car car : cars) {
            carDtos.add(convertToDto(car));
        }
        return carDtos;
    }

    // ─── Get Cars By City ─────────────────────────
    @Override
    public List<CarDto> getCarsByCity(String city) {
        List<Car> cars = carRepository.findByCity(city);
        List<CarDto> carDtos = new ArrayList<>();
        for (Car car : cars) {
            carDtos.add(convertToDto(car));
        }
        return carDtos;
    }

    // ─── Get Cars By Fuel Type ────────────────────
    @Override
    public List<CarDto> getCarsByFuelType(FuelType fuelType) {
        List<Car> cars = carRepository.findByFuelType(fuelType);
        List<CarDto> carDtos = new ArrayList<>();
        for (Car car : cars) {
            carDtos.add(convertToDto(car));
        }
        return carDtos;
    }

    // ─── Get Cars By Status ───────────────────────
    @Override
    public List<CarDto> getCarsByStatus(CarStatus carStatus) {
        List<Car> cars = carRepository.findByCarStatus(carStatus);
        List<CarDto> carDtos = new ArrayList<>();
        for (Car car : cars) {
            carDtos.add(convertToDto(car));
        }
        return carDtos;
    }

    // ─── Get Cars By Price Range ──────────────────
    @Override
    public List<CarDto> getCarsByPriceRange(double minPrice, double maxPrice) {
        List<Car> cars = carRepository.findByPriceBetween(minPrice, maxPrice);
        List<CarDto> carDtos = new ArrayList<>();
        for (Car car : cars) {
            carDtos.add(convertToDto(car));
        }
        return carDtos;
    }

    // ─── Get Cars By User ─────────────────────────
    @Override
    public List<CarDto> getCarsByUserId(Long userId) {
        List<Car> cars = carRepository.findByUserId(userId);
        List<CarDto> carDtos = new ArrayList<>();
        for (Car car : cars) {
            carDtos.add(convertToDto(car));
        }
        return carDtos;
    }

}