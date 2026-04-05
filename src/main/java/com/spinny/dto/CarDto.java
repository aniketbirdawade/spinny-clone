package com.spinny.dto;

import com.spinny.entity.Car.CarStatus;
import com.spinny.entity.Car.FuelType;
import com.spinny.entity.Car.TransmissionType;

public class CarDto {

    private Long id;
    private String brand;
    private String model;
    private int year;
    private double price;
    private int kilometersDriven;
    private FuelType fuelType;
    private TransmissionType transmissionType;
    private CarStatus carStatus;
    private String color;
    private String description;
    private String city;
    private Long userId;
    private Long sellerId;      // ← Added sellerId

    // ─── Default Constructor ──────────────────────
    public CarDto() {
    }

    // ─── Parameterized Constructor ────────────────
    public CarDto(Long id, String brand, String model, int year, double price,
                  int kilometersDriven, FuelType fuelType,
                  TransmissionType transmissionType, CarStatus carStatus,
                  String color, String description, String city,
                  Long userId, Long sellerId) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
        this.kilometersDriven = kilometersDriven;
        this.fuelType = fuelType;
        this.transmissionType = transmissionType;
        this.carStatus = carStatus;
        this.color = color;
        this.description = description;
        this.city = city;
        this.userId = userId;
        this.sellerId = sellerId;
    }

    // ─── Getters ──────────────────────────────────
    public Long getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public double getPrice() {
        return price;
    }

    public int getKilometersDriven() {
        return kilometersDriven;
    }

    public FuelType getFuelType() {
        return fuelType;
    }

    public TransmissionType getTransmissionType() {
        return transmissionType;
    }

    public CarStatus getCarStatus() {
        return carStatus;
    }

    public String getColor() {
        return color;
    }

    public String getDescription() {
        return description;
    }

    public String getCity() {
        return city;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getSellerId() {
        return sellerId;
    }

    // ─── Setters ──────────────────────────────────
    public void setId(Long id) {
        this.id = id;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setKilometersDriven(int kilometersDriven) {
        this.kilometersDriven = kilometersDriven;
    }

    public void setFuelType(FuelType fuelType) {
        this.fuelType = fuelType;
    }

    public void setTransmissionType(TransmissionType transmissionType) {
        this.transmissionType = transmissionType;
    }

    public void setCarStatus(CarStatus carStatus) {
        this.carStatus = carStatus;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setSellerId(Long sellerId) {
        this.sellerId = sellerId;
    }

    // ─── ToString ─────────────────────────────────
    @Override
    public String toString() {
        return "CarDto{" +
                "id=" + id +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                ", price=" + price +
                ", kilometersDriven=" + kilometersDriven +
                ", fuelType=" + fuelType +
                ", transmissionType=" + transmissionType +
                ", carStatus=" + carStatus +
                ", color='" + color + '\'' +
                ", description='" + description + '\'' +
                ", city='" + city + '\'' +
                ", userId=" + userId +
                ", sellerId=" + sellerId +
                '}';
    }

}