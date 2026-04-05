package com.spinny.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "cars")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String brand;

    @Column(nullable = false)
    private String model;

    @Column(nullable = false)
    private int year;

    @Column(nullable = false)
    private double price;

    @Column(nullable = false)
    private int kilometersDriven;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FuelType fuelType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransmissionType transmissionType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CarStatus carStatus;

    private String color;

    private String description;

    private String city;

    // ─── Many Cars belong to One User ─────────────
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // ─── Many Cars belong to One Seller ───────────
    @ManyToOne
    @JoinColumn(name = "seller_id", nullable = true)
    private Seller seller;

    // ─── Enums ────────────────────────────────────
    public enum FuelType {
        PETROL, DIESEL, CNG, ELECTRIC, HYBRID
    }

    public enum TransmissionType {
        MANUAL, AUTOMATIC
    }

    public enum CarStatus {
        AVAILABLE, SOLD, UNDER_INSPECTION
    }

    // ─── Default Constructor ──────────────────────
    public Car() {
    }

    // ─── Parameterized Constructor ────────────────
    public Car(Long id, String brand, String model, int year, double price,
               int kilometersDriven, FuelType fuelType,
               TransmissionType transmissionType, CarStatus carStatus,
               String color, String description, String city,
               User user, Seller seller) {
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
        this.user = user;
        this.seller = seller;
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

    public User getUser() {
        return user;
    }

    public Seller getSeller() {
        return seller;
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

    public void setUser(User user) {
        this.user = user;
    }

    public void setSeller(Seller seller) {
        this.seller = seller;
    }

    // ─── ToString ─────────────────────────────────
    @Override
    public String toString() {
        return "Car{" +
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
                ", user=" + user +
                ", seller=" + seller +
                '}';
    }

}