package com.spinny.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.List;

@Entity
@Table(name = "sellers")
public class Seller {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ─── One Seller has One User ──────────────────
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // ─── One Seller has Many Cars ─────────────────
    // mappedBy = "seller" means look at seller field in Car entity
    @OneToMany(mappedBy = "seller")
    private List<Car> cars;

    @Column(nullable = false)
    private String shopName;

    private String shopAddress;

    private String gstin;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SellerType sellerType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SellerStatus sellerStatus;

    // ─── Enums ────────────────────────────────────
    public enum SellerType {
        INDIVIDUAL, DEALER
    }

    public enum SellerStatus {
        ACTIVE, INACTIVE, SUSPENDED
    }

    // ─── Default Constructor ──────────────────────
    public Seller() {
    }

    // ─── Parameterized Constructor ────────────────
    public Seller(Long id, User user, List<Car> cars, String shopName,
                  String shopAddress, String gstin,
                  SellerType sellerType, SellerStatus sellerStatus) {
        this.id = id;
        this.user = user;
        this.cars = cars;
        this.shopName = shopName;
        this.shopAddress = shopAddress;
        this.gstin = gstin;
        this.sellerType = sellerType;
        this.sellerStatus = sellerStatus;
    }

    // ─── Getters ──────────────────────────────────
    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public List<Car> getCars() {
        return cars;
    }

    public String getShopName() {
        return shopName;
    }

    public String getShopAddress() {
        return shopAddress;
    }

    public String getGstin() {
        return gstin;
    }

    public SellerType getSellerType() {
        return sellerType;
    }

    public SellerStatus getSellerStatus() {
        return sellerStatus;
    }

    // ─── Setters ──────────────────────────────────
    public void setId(Long id) {
        this.id = id;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setCars(List<Car> cars) {
        this.cars = cars;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public void setShopAddress(String shopAddress) {
        this.shopAddress = shopAddress;
    }

    public void setGstin(String gstin) {
        this.gstin = gstin;
    }

    public void setSellerType(SellerType sellerType) {
        this.sellerType = sellerType;
    }

    public void setSellerStatus(SellerStatus sellerStatus) {
        this.sellerStatus = sellerStatus;
    }

    // ─── ToString ─────────────────────────────────
    @Override
    public String toString() {
        return "Seller{" +
                "id=" + id +
                ", user=" + user +
                ", shopName='" + shopName + '\'' +
                ", shopAddress='" + shopAddress + '\'' +
                ", gstin='" + gstin + '\'' +
                ", sellerType=" + sellerType +
                ", sellerStatus=" + sellerStatus +
                '}';
    }

}