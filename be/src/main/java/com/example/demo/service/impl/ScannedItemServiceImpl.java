package com.example.demo.service.impl; // Thay đổi package name phù hợp

import com.example.demo.entity.ScannedItem;
import com.example.demo.entity.User;
import com.example.demo.entity.WasteType;
import com.example.demo.entity.Order; // Cần import Order nếu dùng để gán
import com.example.demo.repository.ScannedItemRepository;
import com.example.demo.repository.UserRepository; // Cần để tìm User
import com.example.demo.repository.WasteTypeRepository; // Cần để tìm WasteType
import com.example.demo.repository.OrderRepository; // Cần để tìm Order (nếu xử lý gán ở đây)
import com.example.demo.service.ScannedItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ScannedItemServiceImpl implements ScannedItemService {

    private final ScannedItemRepository scannedItemRepository;
    private final UserRepository userRepository; // Dependency để tìm User
    private final WasteTypeRepository wasteTypeRepository; // Dependency để tìm WasteType
    // private final OrderRepository orderRepository; // Có thể cần nếu xử lý gán Order ở đây

    @Autowired
    public ScannedItemServiceImpl(ScannedItemRepository scannedItemRepository,
                                  UserRepository userRepository,
                                  WasteTypeRepository wasteTypeRepository
                                  /*, OrderRepository orderRepository */) {
        this.scannedItemRepository = scannedItemRepository;
        this.userRepository = userRepository;
        this.wasteTypeRepository = wasteTypeRepository;
        // this.orderRepository = orderRepository;
    }

    @Override
    @Transactional
    public ScannedItem createScannedItem(ScannedItem scannedItem, Integer userId, Integer wasteTypeId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id " + userId));
        WasteType wasteType = wasteTypeRepository.findById(wasteTypeId)
                .orElseThrow(() -> new RuntimeException("Waste type not found with id " + wasteTypeId));

        scannedItem.setUser(user); // Gán User
        scannedItem.setWasteType(wasteType); // Gán WasteType
        scannedItem.setScannedAt(LocalDateTime.now()); // Đặt thời gian quét mặc định
        // Order sẽ được gán sau nếu ScannedItem được thêm vào Order

        return scannedItemRepository.save(scannedItem);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ScannedItem> getScannedItemById(Integer id) {
        return scannedItemRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ScannedItem> getAllScannedItems() {
        return scannedItemRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ScannedItem> getScannedItemsByUser(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id " + userId));
        return scannedItemRepository.findByUser(user);
        // Hoặc đơn giản hơn: return scannedItemRepository.findByUserId(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ScannedItem> getScannedItemsByWasteType(Integer wasteTypeId) {
         WasteType wasteType = wasteTypeRepository.findById(wasteTypeId)
                 .orElseThrow(() -> new RuntimeException("Waste type not found with id " + wasteTypeId));
         return scannedItemRepository.findByWasteType(wasteType);
         // Hoặc đơn giản hơn: return scannedItemRepository.findByWasteTypeId(wasteTypeId);
    }

     @Override
     @Transactional(readOnly = true)
     public List<ScannedItem> getScannedItemsByOrder(Integer orderId) {
         return scannedItemRepository.findByOrderId(orderId);
     }

     @Override
     @Transactional(readOnly = true)
     public List<ScannedItem> getUnassignedScannedItems() {
         return scannedItemRepository.findByOrderIsNull();
     }


    @Override
    @Transactional
    public ScannedItem updateScannedItem(Integer id, ScannedItem scannedItemDetails) {
        ScannedItem existingItem = scannedItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Scanned item not found with id " + id));

        // Cập nhật các thuộc tính (không cập nhật User, WasteType, Order trực tiếp ở đây)
        if (scannedItemDetails.getScannedImageUrl() != null) {
            existingItem.setScannedImageUrl(scannedItemDetails.getScannedImageUrl());
        }
        if (scannedItemDetails.getPredictionResult() != null) {
            existingItem.setPredictionResult(scannedItemDetails.getPredictionResult());
        }


        return scannedItemRepository.save(existingItem);
    }

    @Override
    @Transactional
    public void deleteScannedItem(Integer id) {
        if (!scannedItemRepository.existsById(id)) {
            throw new RuntimeException("Scanned item not found with id " + id);
        }
        scannedItemRepository.deleteById(id);
    }

}