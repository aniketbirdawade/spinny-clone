package com.spinny.dto;

import com.spinny.entity.User.Role;

public class UserDto {

    private Long id;
    private String fullName;
    private String email;
    private String password;
    private String phone;
    private String city;
    private String state;
    private Role role;

    // ─── Default Constructor ──────────────────────
    public UserDto() {
    }

    // ─── Parameterized Constructor ────────────────
    public UserDto(Long id, String fullName, String email, String password,
                   String phone, String city, String state, Role role) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.city = city;
        this.state = state;
        this.role = role;
    }

    // ─── Getters ──────────────────────────────────
    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getPhone() {
        return phone;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public Role getRole() {
        return role;
    }

    // ─── Setters ──────────────────────────────────
    public void setId(Long id) {
        this.id = id;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    // ─── ToString ─────────────────────────────────
    @Override
    public String toString() {
        return "UserDto{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", phone='" + phone + '\'' +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", role=" + role +
                '}';
    }

}