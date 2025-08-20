package com.example.demo.entity;

import java.time.LocalDateTime;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "order_code", unique = true, nullable = false, length = 50)
    private String orderCode;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "collection_schedule")
    private LocalDateTime collectionSchedule;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @Column(name = "status", nullable = false, length = 20)
    private String status; // Ví dụ: 'Đang chờ', 'Đã hoàn thành'

    // Mối quan hệ Many-to-One với User
    @ManyToOne(fetch = FetchType.LAZY) // Sử dụng FetchType.LAZY để tải User khi cần thiết
    @JoinColumn(name = "user_id") // Tên cột khóa ngoại trong bảng orders
    private User user;

    // Mối quan hệ One-to-Many với ScannedItem
     // mappedBy chỉ ra tên thuộc tính trong lớp ScannedItem quản lý mối quan hệ này
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<ScannedItem> scannedItems;

    // Constructors
    public Order() {
    }

    public Order(String orderCode, LocalDateTime createdAt, LocalDateTime collectionSchedule, String notes, String status, User user) {
        this.orderCode = orderCode;
        this.createdAt = createdAt;
        this.collectionSchedule = collectionSchedule;
        this.notes = notes;
        this.status = status;
        this.user = user;
    }

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getOrderCode() {
        return orderCode;
    }

    public void setOrderCode(String orderCode) {
        this.orderCode = orderCode;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getCollectionSchedule() {
        return collectionSchedule;
    }

    public void setCollectionSchedule(LocalDateTime collectionSchedule) {
        this.collectionSchedule = collectionSchedule;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Set<ScannedItem> getScannedItems() {
        return scannedItems;
    }

    public void setScannedItems(Set<ScannedItem> scannedItems) {
        this.scannedItems = scannedItems;
    }

    @Override
    public String toString() {
        return "Order{" +
               "id=" + id +
               ", orderCode='" + orderCode + '\'' +
               ", status='" + status + '\'' +
               '}';
    }
}