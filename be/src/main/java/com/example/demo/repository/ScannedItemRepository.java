package com.example.demo.repository; // Thay đổi package name phù hợp

import com.example.demo.entity.ScannedItem;
import com.example.demo.entity.User;
import com.example.demo.entity.WasteType;
import com.example.demo.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScannedItemRepository extends JpaRepository<ScannedItem, Integer> {
    List<ScannedItem> findByUser(User user); // Tìm các mục đã quét bởi một User cụ thể
    List<ScannedItem> findByUserId(Integer userId); // Hoặc tìm theo ID của User

    List<ScannedItem> findByWasteType(WasteType wasteType); // Tìm các mục theo Loại rác
    List<ScannedItem> findByWasteTypeId(Integer wasteTypeId); // Hoặc tìm theo ID của Loại rác

    List<ScannedItem> findByOrder(Order order); // Tìm các mục thuộc một Order cụ thể
    List<ScannedItem> findByOrderId(Integer orderId); // Hoặc tìm theo ID của Order

    List<ScannedItem> findByOrderIsNull(); // Tìm các mục chưa thuộc Order nào
}