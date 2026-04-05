package com.spinny.dto;

import com.spinny.entity.TestDrive.TestDriveStatus;
import java.time.LocalDate;
import java.time.LocalTime;

public class TestDriveDto {

    private Long id;
    private Long userId;        // instead of full User object
    private Long carId;         // instead of full Car object
    private LocalDate testDriveDate;
    private LocalTime testDriveTime;
    private String location;
    private TestDriveStatus testDriveStatus;
    private String remarks;

    // ─── Default Constructor ──────────────────────
    public TestDriveDto() {
    }

    // ─── Parameterized Constructor ────────────────
    public TestDriveDto(Long id, Long userId, Long carId,
                        LocalDate testDriveDate, LocalTime testDriveTime,
                        String location, TestDriveStatus testDriveStatus,
                        String remarks) {
        this.id = id;
        this.userId = userId;
        this.carId = carId;
        this.testDriveDate = testDriveDate;
        this.testDriveTime = testDriveTime;
        this.location = location;
        this.testDriveStatus = testDriveStatus;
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

    public LocalDate getTestDriveDate() {
        return testDriveDate;
    }

    public LocalTime getTestDriveTime() {
        return testDriveTime;
    }

    public String getLocation() {
        return location;
    }

    public TestDriveStatus getTestDriveStatus() {
        return testDriveStatus;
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

    public void setTestDriveDate(LocalDate testDriveDate) {
        this.testDriveDate = testDriveDate;
    }

    public void setTestDriveTime(LocalTime testDriveTime) {
        this.testDriveTime = testDriveTime;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setTestDriveStatus(TestDriveStatus testDriveStatus) {
        this.testDriveStatus = testDriveStatus;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    // ─── ToString ─────────────────────────────────
    @Override
    public String toString() {
        return "TestDriveDto{" +
                "id=" + id +
                ", userId=" + userId +
                ", carId=" + carId +
                ", testDriveDate=" + testDriveDate +
                ", testDriveTime=" + testDriveTime +
                ", location='" + location + '\'' +
                ", testDriveStatus=" + testDriveStatus +
                ", remarks='" + remarks + '\'' +
                '}';
    }

}