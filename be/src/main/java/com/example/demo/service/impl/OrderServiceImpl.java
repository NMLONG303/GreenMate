package com.example.demo.service.impl; // Thay đổi package name phù hợp

import com.example.demo.entity.Order;
import com.example.demo.entity.User;
import com.example.demo.entity.ScannedItem;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.UserRepository; // Cần để tìm User
import com.example.demo.repository.ScannedItemRepository; // Cần để tìm ScannedItem
import com.example.demo.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID; // Dùng để tạo order code đơn giản

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository; // Dependency để tìm User
    private final ScannedItemRepository scannedItemRepository; // Dependency để tìm ScannedItem

    @Autowired
    public OrderServiceImpl(OrderRepository orderRepository,
                            UserRepository userRepository,
                            ScannedItemRepository scannedItemRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.scannedItemRepository = scannedItemRepository;
    }

    @Override
    @Transactional
    public Order createOrder(Integer userId, Set<Integer> scannedItemIds) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id " + userId));

        Set<ScannedItem> itemsToAssign = new HashSet<>();
        if (scannedItemIds != null && !scannedItemIds.isEmpty()) {
            itemsToAssign = new HashSet<>(scannedItemRepository.findAllById(scannedItemIds));
            // Kiểm tra xem tất cả IDs có hợp lệ không và các item chưa có order khác không
             if (itemsToAssign.size() != scannedItemIds.size()) {
                 throw new IllegalArgumentException("One or more scanned items not found.");
             }
             for (ScannedItem item : itemsToAssign) {
                 if (item.getOrder() != null) {
                     throw new IllegalArgumentException("Scanned item with id " + item.getId() + " is already assigned to an order.");
                 }
             }
        }


        Order order = new Order();
        order.setOrderCode(UUID.randomUUID().toString()); // Tạo order code đơn giản, có thể dùng cơ chế khác
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus("Đang chờ"); // Trạng thái mặc định
        order.setUser(user); // Gán User
        order.setScannedItems(itemsToAssign); // Gán các items

        // Lưu Order trước để có ID, sau đó cập nhật Order cho các ScannedItem
        Order savedOrder = orderRepository.save(order);

        // Cập nhật Order cho từng ScannedItem
        for (ScannedItem item : itemsToAssign) {
            item.setOrder(savedOrder);
            scannedItemRepository.save(item); // Lưu lại ScannedItem để cập nhật khóa ngoại
        }

        return savedOrder;
    }


    @Override
    @Transactional(readOnly = true)
    public Optional<Order> getOrderById(Integer id) {
        return orderRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Order> getOrderByOrderCode(String orderCode) {
        return orderRepository.findByOrderCode(orderCode);
    }


    @Override
    @Transactional(readOnly = true)
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> getOrdersByUser(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id " + userId));
        return orderRepository.findByUser(user);
        // Hoặc đơn giản hơn: return orderRepository.findByUserId(userId);
    }

     @Override
     @Transactional(readOnly = true)
     public List<Order> getOrdersByStatus(String status) {
         return orderRepository.findByStatus(status);
     }

    @Override
    @Transactional(readOnly = true)
    public List<Order> getOrdersByUserAndStatus(Integer userId, String status) {
         User user = userRepository.findById(userId)
                 .orElseThrow(() -> new RuntimeException("User not found with id " + userId));
         return orderRepository.findByUserAndStatus(user, status);
         // Hoặc đơn giản hơn: return orderRepository.findByUserIdAndStatus(userId, status);
    }


    @Override
    @Transactional
    public Order updateOrder(Integer id, Order orderDetails) {
        Order existingOrder = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id " + id));

        // Cập nhật thông tin (không cập nhật User, ScannedItems, OrderCode, CreatedAt)
        if (orderDetails.getCollectionSchedule() != null) {
            existingOrder.setCollectionSchedule(orderDetails.getCollectionSchedule());
        }
        if (orderDetails.getNotes() != null) {
            existingOrder.setNotes(orderDetails.getNotes());
        }
        // Cập nhật status dùng phương thức riêng updateOrderStatus

        return orderRepository.save(existingOrder);
    }

     @Override
     @Transactional
     public Order updateOrderStatus(Integer orderId, String newStatus) {
         Order existingOrder = orderRepository.findById(orderId)
                 .orElseThrow(() -> new RuntimeException("Order not found with id " + orderId));

         // Có thể thêm logic kiểm tra trạng thái hợp lệ ở đây
         existingOrder.setStatus(newStatus);
         return orderRepository.save(existingOrder);
     }


    @Override
    @Transactional
    public void deleteOrder(Integer id) {
        Order orderToDelete = orderRepository.findById(id)
             .orElseThrow(() -> new RuntimeException("Order not found with id " + id));


        orderRepository.delete(orderToDelete); 
    }

}