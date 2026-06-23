package com.example.SuppliersModule.repository;

import com.example.SuppliersModule.dto.SupplierDto;
import com.example.SuppliersModule.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierRepository extends JpaRepository<Supplier,Integer> {
}
