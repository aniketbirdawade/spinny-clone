package com.spinny.dto;

import com.spinny.entity.Seller.SellerStatus;
import com.spinny.entity.Seller.SellerType;

public class SellerDto {

    private Long id;
    private Long userId;         // instead of full User object
    private String shopName;
    private String shopAddress;
    private String gstin;
    private SellerType sellerType;
    private SellerStatus sellerStatus;

    // ─── Default Constructor ──────────────────────
    public SellerDto() {
    }

    // ─── Parameterized Constructor ────────────────
    public SellerDto(Long id, Long userId, String shopName,
                     String shopAddress, String gstin,
                     SellerType sellerType, SellerStatus sellerStatus) {
        this.id = id;
        this.userId = userId;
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

    public Long getUserId() {
        return userId;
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

    public void setUserId(Long userId) {
        this.userId = userId;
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
        return "SellerDto{" +
                "id=" + id +
                ", userId=" + userId +
                ", shopName='" + shopName + '\'' +
                ", shopAddress='" + shopAddress + '\'' +
                ", gstin='" + gstin + '\'' +
                ", sellerType=" + sellerType +
                ", sellerStatus=" + sellerStatus +
                '}';
    }

}