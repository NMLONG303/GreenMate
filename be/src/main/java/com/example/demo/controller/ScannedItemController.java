package com.example.demo.controller; // Thay đổi package name phù hợp

import com.example.demo.entity.ScannedItem;
import com.example.demo.service.ScannedItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/scanned-items")
public class ScannedItemController {

    private final ScannedItemService scannedItemService;

    @Autowired
    public ScannedItemController(ScannedItemService scannedItemService) {
        this.scannedItemService = scannedItemService;
    }


    @PostMapping
    public ResponseEntity<?> createScannedItem(@RequestBody ScannedItem scannedItem,
                                               @RequestParam Integer userId, 
                                               @RequestParam Integer wasteTypeId) {
        try {
            ScannedItem createdItem = scannedItemService.createScannedItem(scannedItem, userId, wasteTypeId);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdItem);
        } catch (RuntimeException e) { 
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage()); 
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ScannedItem> getScannedItemById(@PathVariable Integer id) {
        return scannedItemService.getScannedItemById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<ScannedItem> getAllScannedItems() {
        return scannedItemService.getAllScannedItems();
    }


    @GetMapping("/by-user/{userId}")
    public ResponseEntity<?> getScannedItemsByUser(@PathVariable Integer userId) {
        try {
             List<ScannedItem> items = scannedItemService.getScannedItemsByUser(userId);
             return ResponseEntity.ok(items);
        } catch (RuntimeException e) { // Bắt lỗi User not found
             return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage()); 
        } catch (Exception e) {
             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred: " + e.getMessage());
        }
    }

     @GetMapping("/by-waste-type/{wasteTypeId}")
     public ResponseEntity<?> getScannedItemsByWasteType(@PathVariable Integer wasteTypeId) {
         try {
             List<ScannedItem> items = scannedItemService.getScannedItemsByWasteType(wasteTypeId);
             return ResponseEntity.ok(items);
         } catch (RuntimeException e) { 
              return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
         } catch (Exception e) {
              return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred: " + e.getMessage());
         }
     }


     @GetMapping("/by-order/{orderId}")
     public List<ScannedItem> getScannedItemsByOrder(@PathVariable Integer orderId) {

         return scannedItemService.getScannedItemsByOrder(orderId);
     }

     @GetMapping("/unassigned")
     public List<ScannedItem> getUnassignedScannedItems() {
         return scannedItemService.getUnassignedScannedItems();
     }


    @PutMapping("/{id}")
    public ResponseEntity<?> updateScannedItem(@PathVariable Integer id, @RequestBody ScannedItem scannedItemDetails) {
         try {
            ScannedItem updatedItem = scannedItemService.updateScannedItem(id, scannedItemDetails);
            return ResponseEntity.ok(updatedItem);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build(); 
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteScannedItem(@PathVariable Integer id) {
        try {
            scannedItemService.deleteScannedItem(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) { // Bắt lỗi ScannedItem not found
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred: " + e.getMessage());
        }
    }


}