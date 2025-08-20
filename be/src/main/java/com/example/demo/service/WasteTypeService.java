package com.example.demo.service; // Thay đổi package name phù hợp

import com.example.demo.entity.WasteType;
import java.util.List;
import java.util.Optional;

public interface WasteTypeService {
    WasteType createWasteType(WasteType wasteType);
    Optional<WasteType> getWasteTypeById(Integer id);
    Optional<WasteType> getWasteTypeByName(String name);
    List<WasteType> getAllWasteTypes();
    WasteType updateWasteType(Integer id, WasteType wasteTypeDetails);
    void deleteWasteType(Integer id);
    boolean isWasteTypeNameExists(String name);
}