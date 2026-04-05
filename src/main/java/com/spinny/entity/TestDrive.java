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
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "test_drives")
public class TestDrive {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ─── Many TestDrives belong to One User ───────
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // ─── Many TestDrives belong to One Car ────────
    @ManyToOne
    @JoinColumn(name = "car_id", nullable = false)
    private Car car;

    @Column(nullable = false)
    private LocalDate testDriveDate;

    @Column(nullable = false)
    private LocalTime testDriveTime;

    @Column(nullable = false)
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TestDriveStatus testDriveStatus;

    private String remarks;

    // ─── Enums ────────────────────────────────────
    public enum TestDriveStatus {
        PENDING, CONFIRMED, COMPLETED, CANCELLED
    }

    // ─── Default Constructor ──────────────────────
    public TestDrive() {
    }

    // ─── Parameterized Constructor ────────────────
    public TestDrive(Long id, User user, Car car,
                     LocalDate testDriveDate, LocalTime testDriveTime,
                     String location, TestDriveStatus testDriveStatus,
                     String remarks) {
        this.id = id;
        this.user = user;
        this.car = car;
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

    public User getUser() {
        return user;
    }

    public Car getCar() {
        return car;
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

    public void setUser(User user) {
        this.user = user;
    }

    public void setCar(Car car) {
        this.car = car;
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
        return "TestDrive{" +
                "id=" + id +
                ", user=" + user +
                ", car=" + car +
                ", testDriveDate=" + testDriveDate +
                ", testDriveTime=" + testDriveTime +
                ", location='" + location + '\'' +
                ", testDriveStatus=" + testDriveStatus +
                ", remarks='" + remarks + '\'' +
                '}';
    }

}