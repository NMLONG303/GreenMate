package com.example.demo.repository; // Thay đổi package name phù hợp

import com.example.demo.entity.Order;
import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {
    Optional<Order> findByOrderCode(String orderCode);
    boolean existsByOrderCode(String orderCode);

    List<Order> findByUser(User user); // Tìm các Order của một User cụ thể
    List<Order> findByUserId(Integer userId); // Hoặc tìm theo ID của User

    List<Order> findByStatus(String status); // Tìm các Order theo trạng thái
    List<Order> findByUserAndStatus(User user, String status); // Tìm Order của User theo trạng thái
    List<Order> findByUserIdAndStatus(Integer userId, String status); // Hoặc tìm theo ID của User và trạng thái

}