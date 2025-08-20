package com.example.demo.controller; // Thay đổi package name phù hợp

import com.example.demo.entity.Order;
import com.example.demo.entity.ScannedItem; // Cần để lấy items của order
import com.example.demo.service.OrderService;
import com.example.demo.service.ScannedItemService; // Có thể cần để lấy items
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set; // Cần import Set


@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final ScannedItemService scannedItemService; // Có thể cần để lấy items của order

    @Autowired
    public OrderController(OrderService orderService, ScannedItemService scannedItemService) {
        this.orderService = orderService;
        this.scannedItemService = scannedItemService;
    }
    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody Order orderRequest, 
                                         @RequestParam Integer userId, 
                                         @RequestParam(required = false) Set<Integer> scannedItemIds 
                                         ) { 
        try {

            Order createdOrder = orderService.createOrder(userId, scannedItemIds);


            return ResponseEntity.status(HttpStatus.CREATED).body(createdOrder);
        } catch (RuntimeException e) { 
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage()); 
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Integer id) {
        return orderService.getOrderById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/code/{orderCode}")
    public ResponseEntity<Order> getOrderByOrderCode(@PathVariable String orderCode) {
        return orderService.getOrderByOrderCode(orderCode)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }


    @GetMapping("/by-user/{userId}")
    public ResponseEntity<?> getOrdersByUser(@PathVariable Integer userId) {
        try {
            List<Order> orders = orderService.getOrdersByUser(userId);
            return ResponseEntity.ok(orders);
        } catch (RuntimeException e) { // Bắt lỗi User not found
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage()); // 404 Not Found
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred: " + e.getMessage());
        }
    }


     @GetMapping("/by-status/{status}")
     public List<Order> getOrdersByStatus(@PathVariable String status) {
         return orderService.getOrdersByStatus(status);
     }

     @GetMapping("/by-user/{userId}/status/{status}")
     public ResponseEntity<?> getOrdersByUserAndStatus(@PathVariable Integer userId, @PathVariable String status) {
         try {
             List<Order> orders = orderService.getOrdersByUserAndStatus(userId, status);
             return ResponseEntity.ok(orders);
         } catch (RuntimeException e) { // Bắt lỗi User not found
             return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage()); // 404 Not Found
         } catch (Exception e) {
             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred: " + e.getMessage());
         }
     }



    @GetMapping("/{orderId}/scanned-items")
    public List<ScannedItem> getScannedItemsByOrder(@PathVariable Integer orderId) {
         return scannedItemService.getScannedItemsByOrder(orderId);

    }


    @PutMapping("/{id}")
    public ResponseEntity<?> updateOrder(@PathVariable Integer id, @RequestBody Order orderDetails) {
        try {
            Order updatedOrder = orderService.updateOrder(id, orderDetails);
            return ResponseEntity.ok(updatedOrder);
        } catch (RuntimeException e) { 
            return ResponseEntity.notFound().build(); 
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred: " + e.getMessage());
        }
    }


     @PutMapping("/{id}/status")
     public ResponseEntity<?> updateOrderStatus(@PathVariable Integer id, @RequestBody Order statusUpdateDetails) { 
         try {
             if (statusUpdateDetails == null || statusUpdateDetails.getStatus() == null) {
                 return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Status is required in the request body.");
             }
             Order updatedOrder = orderService.updateOrderStatus(id, statusUpdateDetails.getStatus());
             return ResponseEntity.ok(updatedOrder);
         } catch (RuntimeException e) { 
             return ResponseEntity.notFound().build(); 
         } catch (Exception e) {
             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred: " + e.getMessage());
         }
     }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOrder(@PathVariable Integer id) {
        try {
            orderService.deleteOrder(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) { // Bắt lỗi Order not found
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred: " + e.getMessage());
        }
    }

}