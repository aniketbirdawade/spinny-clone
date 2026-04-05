package com.spinny.dto;

import com.spinny.entity.Buyer.BuyerStatus;

public class BuyerDto {

    private Long id;
    private Long userId;       // instead of full User object
    private Long carId;        // instead of full Car object
    private BuyerStatus buyerStatus;
    private String remarks;

    // ─── Default Constructor ──────────────────────
    public BuyerDto() {
    }

    // ─── Parameterized Constructor ────────────────
    public BuyerDto(Long id, Long userId, Long carId,
                    BuyerStatus buyerStatus, String remarks) {
        this.id = id;
        this.userId = userId;
        this.carId = carId;
        this.buyerStatus = buyerStatus;
        this.remarks = remarks;
    }

    // ─── Getters ──────────────────────────────────
    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getCarId() {
        return carId;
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

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setCarId(Long carId) {
        this.carId = carId;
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
        return "BuyerDto{" +
                "id=" + id +
                ", userId=" + userId +
                ", carId=" + carId +
                ", buyerStatus=" + buyerStatus +
                ", remarks='" + remarks + '\'' +
                '}';
    }

}