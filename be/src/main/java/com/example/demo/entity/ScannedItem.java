package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "scanned_items")
public class ScannedItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "scanned_image_url", length = 255)
    private String scannedImageUrl;

    @Column(name = "prediction_result", length = 50)
    private String predictionResult;

    @Column(name = "scanned_at", nullable = false)
    private LocalDateTime scannedAt;

    // Mối quan hệ Many-to-One với User
    @ManyToOne(fetch = FetchType.LAZY) // Sử dụng FetchType.LAZY
    @JoinColumn(name = "user_id") // Tên cột khóa ngoại trong bảng scanned_items
    private User user;

    // Mối quan hệ Many-to-One với WasteType
    @ManyToOne(fetch = FetchType.LAZY) // Sử dụng FetchType.LAZY
    @JoinColumn(name = "waste_type_id") // Tên cột khóa ngoại trong bảng scanned_items
    private WasteType wasteType;

    // Mối quan hệ Many-to-One với Order (có thể null)
    @ManyToOne(fetch = FetchType.LAZY) // Sử dụng FetchType.LAZY
    @JoinColumn(name = "order_id") // Tên cột khóa ngoại trong bảng scanned_items
    private Order order;


    // Constructors
    public ScannedItem() {
    }

    public ScannedItem(String scannedImageUrl, String predictionResult, LocalDateTime scannedAt, User user, WasteType wasteType, Order order) {
        this.scannedImageUrl = scannedImageUrl;
        this.predictionResult = predictionResult;
        this.scannedAt = scannedAt;
        this.user = user;
        this.wasteType = wasteType;
        this.order = order;
    }

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getScannedImageUrl() {
        return scannedImageUrl;
    }

    public void setScannedImageUrl(String scannedImageUrl) {
        this.scannedImageUrl = scannedImageUrl;
    }

    public String getPredictionResult() {
        return predictionResult;
    }

    public void setPredictionResult(String predictionResult) {
        this.predictionResult = predictionResult;
    }

    public LocalDateTime getScannedAt() {
        return scannedAt;
    }

    public void setScannedAt(LocalDateTime scannedAt) {
        this.scannedAt = scannedAt;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public WasteType getWasteType() {
        return wasteType;
    }

    public void setWasteType(WasteType wasteType) {
        this.wasteType = wasteType;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    @Override
    public String toString() {
        return "ScannedItem{" +
               "id=" + id +
               ", predictionResult='" + predictionResult + '\'' +
               '}';
    }
}
