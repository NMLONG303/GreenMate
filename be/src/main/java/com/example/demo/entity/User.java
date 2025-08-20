package com.example.demo.entity; // Thay đổi package name phù hợp

import jakarta.persistence.CascadeType; // Sử dụng jakarta.persistence cho Spring Boot 3+
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.Set; // Import Set

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    @Column(name = "address", length = 255)
    private String address;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;

    @Column(name = "password", nullable = false, length = 60) // Thêm thuộc tính password
    private String password;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "level") // Ánh xạ với cột level
    private Integer level = 1; // Giá trị mặc định

    @Column(name = "reward_points") // Ánh xạ với cột reward_points
    private Integer rewardPoints = 0; // Giá trị mặc định





    // Constructors
    public User() {
        this.createdAt = LocalDateTime.now(); // Thiết lập thời gian tạo mặc định
    }

    // Constructor khi tạo User với mật khẩu (chưa mã hóa)
    public User(String fullName, String address, String phoneNumber, String password) {
        this.fullName = fullName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.password = password; // Mật khẩu sẽ được mã hóa sau khi gọi saveUser
        this.createdAt = LocalDateTime.now(); // Thiết lập thời gian tạo mặc định
        this.level = 1;
        this.rewardPoints = 0;
    }

     // Constructor đầy đủ
    public User(String fullName, String address, String phoneNumber, String password, LocalDateTime createdAt, Integer level, Integer rewardPoints) {
        this.fullName = fullName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.password = password;
        this.createdAt = createdAt;
        this.level = level;
        this.rewardPoints = rewardPoints;
    }


    // Getters and Setters (Đã thêm cho password, level và rewardPoints)
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public Integer getRewardPoints() {
        return rewardPoints;
    }

    public void setRewardPoints(Integer rewardPoints) {
        this.rewardPoints = rewardPoints;
    }


    @Override
    public String toString() {
        return "User{" +
               "id=" + id +
               ", fullName='" + fullName + '\'' +
               ", level=" + level +
               ", rewardPoints=" + rewardPoints +
               '}';
    }
}
