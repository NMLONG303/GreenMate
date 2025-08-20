package com.example.demo.service; // Thay đổi package name phù hợp

import com.example.demo.entity.ScannedItem;
import com.example.demo.entity.User;
import com.example.demo.entity.WasteType;

import java.util.List;
import java.util.Optional;

public interface ScannedItemService {
    ScannedItem createScannedItem(ScannedItem scannedItem, Integer userId, Integer wasteTypeId); // Tạo mới, gán User và WasteType
    Optional<ScannedItem> getScannedItemById(Integer id);
    List<ScannedItem> getAllScannedItems();
    List<ScannedItem> getScannedItemsByUser(Integer userId);
    List<ScannedItem> getScannedItemsByWasteType(Integer wasteTypeId);
    List<ScannedItem> getScannedItemsByOrder(Integer orderId);
    List<ScannedItem> getUnassignedScannedItems(); // Lấy các mục chưa thuộc Order nào
    ScannedItem updateScannedItem(Integer id, ScannedItem scannedItemDetails); // Cập nhật thông tin (không gán Order ở đây)
    void deleteScannedItem(Integer id);

}