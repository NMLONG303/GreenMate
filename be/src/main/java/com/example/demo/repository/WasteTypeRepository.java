package com.example.demo.repository; // Thay đổi package name phù hợp

import com.example.demo.entity.WasteType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WasteTypeRepository extends JpaRepository<WasteType, Integer> {
    Optional<WasteType> findByName(String name);
    boolean existsByName(String name);
}