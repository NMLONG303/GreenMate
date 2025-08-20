package com.example.demo.service.impl; // Thay đổi package name phù hợp

import com.example.demo.entity.WasteType;
import com.example.demo.repository.WasteTypeRepository;
import com.example.demo.service.WasteTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class WasteTypeServiceImpl implements WasteTypeService {

    private final WasteTypeRepository wasteTypeRepository;

    @Autowired
    public WasteTypeServiceImpl(WasteTypeRepository wasteTypeRepository) {
        this.wasteTypeRepository = wasteTypeRepository;
    }

    @Override
    @Transactional
    public WasteType createWasteType(WasteType wasteType) {
        if (wasteTypeRepository.existsByName(wasteType.getName())) {
            throw new IllegalArgumentException("Waste type name already exists: " + wasteType.getName());
        }
        return wasteTypeRepository.save(wasteType);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<WasteType> getWasteTypeById(Integer id) {
        return wasteTypeRepository.findById(id);
    }

     @Override
     @Transactional(readOnly = true)
     public Optional<WasteType> getWasteTypeByName(String name) {
         return wasteTypeRepository.findByName(name);
     }

    @Override
    @Transactional(readOnly = true)
    public List<WasteType> getAllWasteTypes() {
        return wasteTypeRepository.findAll();
    }

    @Override
    @Transactional
    public WasteType updateWasteType(Integer id, WasteType wasteTypeDetails) {
        WasteType existingWasteType = wasteTypeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Waste type not found with id " + id));

        if (wasteTypeDetails.getName() != null && !wasteTypeDetails.getName().equals(existingWasteType.getName())) {
             // Kiểm tra trùng tên mới nếu khác tên cũ
             if (wasteTypeRepository.existsByName(wasteTypeDetails.getName())) {
                  throw new IllegalArgumentException("New waste type name already exists: " + wasteTypeDetails.getName());
             }
             existingWasteType.setName(wasteTypeDetails.getName());
        }
        if (wasteTypeDetails.getDescription() != null) {
            existingWasteType.setDescription(wasteTypeDetails.getDescription());
        }

        return wasteTypeRepository.save(existingWasteType);
    }

    @Override
    @Transactional
    public void deleteWasteType(Integer id) {
        if (!wasteTypeRepository.existsById(id)) {
            throw new RuntimeException("Waste type not found with id " + id);
        }
        wasteTypeRepository.deleteById(id);
    }

     @Override
     public boolean isWasteTypeNameExists(String name) {
         return wasteTypeRepository.existsByName(name);
     }
}