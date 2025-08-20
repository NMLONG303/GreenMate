package com.example.demo.controller; // Thay đổi package name phù hợp

import com.example.demo.entity.WasteType;
import com.example.demo.service.WasteTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/waste-types")
public class WasteTypeController {

    private final WasteTypeService wasteTypeService;

    @Autowired
    public WasteTypeController(WasteTypeService wasteTypeService) {
        this.wasteTypeService = wasteTypeService;
    }

    @PostMapping
    public ResponseEntity<?> createWasteType(@RequestBody WasteType wasteType) {
        try {
            WasteType createdWasteType = wasteTypeService.createWasteType(wasteType);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdWasteType);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<WasteType> getWasteTypeById(@PathVariable Integer id) {
        return wasteTypeService.getWasteTypeById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

     @GetMapping("/name/{name}")
     public ResponseEntity<WasteType> getWasteTypeByName(@PathVariable String name) {
         return wasteTypeService.getWasteTypeByName(name)
                 .map(ResponseEntity::ok)
                 .orElseGet(() -> ResponseEntity.notFound().build());
     }

    @GetMapping
    public List<WasteType> getAllWasteTypes() {
        return wasteTypeService.getAllWasteTypes();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateWasteType(@PathVariable Integer id, @RequestBody WasteType wasteTypeDetails) throws IllegalArgumentException {
        try {
            WasteType updatedWasteType = wasteTypeService.updateWasteType(id, wasteTypeDetails);
            return ResponseEntity.ok(updatedWasteType);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteWasteType(@PathVariable Integer id) {
        try {
            wasteTypeService.deleteWasteType(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred: " + e.getMessage());
        }
    }
}