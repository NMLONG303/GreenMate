package com.example.demo.dto; // Thay đổi package name phù hợp với project của bạn

public class LoginRequest {
    private String phoneNumber; // Tên thuộc tính này nên khớp với tên field bạn gửi từ frontend
    private String password;

    // Constructors (tùy chọn)
    public LoginRequest() {
    }

    public LoginRequest(String phoneNumber, String password) {
        this.phoneNumber = phoneNumber;
        this.password = password;
    }

    // Getters and Setters (Bắt buộc cho Spring)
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
}