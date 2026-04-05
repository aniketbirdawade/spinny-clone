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
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "buyers")
public class Buyer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ─── One Buyer has One User ───────────────────
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // ─── Many Buyers can enquire One Car ──────────
    @ManyToOne
    @JoinColumn(name = "car_id", nullable = false)
    private Car car;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BuyerStatus buyerStatus;

    private String remarks;

    // ─── Enums ────────────────────────────────────
    public enum BuyerStatus {
        ENQUIRED, NEGOTIATING, PURCHASED, CANCELLED
    }

    // ─── Default Constructor ──────────────────────
    public Buyer() {
    }

    // ─── Parameterized Constructor ────────────────
    public Buyer(Long id, User user, Car car,
                 BuyerStatus buyerStatus, String remarks) {
        this.id = id;
        this.user = user;
        this.car = car;
        this.buyerStatus = buyerStatus;
        this.remarks = remarks;
    }

    // ─── Getters ──────────────────────────────────
    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Car getCar() {
        return car;
    }

    public BuyerStatus getBuyerStatus() {
        return buyerStatus;
    }

    public String getRemarks() {
        return remarks;
    }

    // ─── Setters ──────────────────────────────────
    public void setId(Long id) {
        this.id = id;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public void setBuyerStatus(BuyerStatus buyerStatus) {
        this.buyerStatus = buyerStatus;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    // ─── ToString ─────────────────────────────────
    @Override
    public String toString() {
        return "Buyer{" +
                "id=" + id +
                ", user=" + user +
                ", car=" + car +
                ", buyerStatus=" + buyerStatus +
                ", remarks='" + remarks + '\'' +
                '}';
    }

}