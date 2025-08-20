package com.example.demo.service; // Thay đổi package name phù hợp

import com.example.demo.entity.Order;
import java.util.List;
import java.util.Optional;
import java.util.Set; // Cần import Set

public interface OrderService {
    // Phương thức tạo Order có thể cần danh sách các scanned item ids
    Order createOrder(Integer userId, Set<Integer> scannedItemIds);
    Optional<Order> getOrderById(Integer id);
    Optional<Order> getOrderByOrderCode(String orderCode);
    List<Order> getAllOrders();
    List<Order> getOrdersByUser(Integer userId);
    List<Order> getOrdersByStatus(String status);
    List<Order> getOrdersByUserAndStatus(Integer userId, String status);
    Order updateOrder(Integer id, Order orderDetails); // Cập nhật thông tin (không gán/bỏ gán items)
    void deleteOrder(Integer id);

    // Phương thức nghiệp vụ: cập nhật trạng thái
    Order updateOrderStatus(Integer orderId, String newStatus);

}