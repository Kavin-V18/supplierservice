package com.example.SuppliersModule.service;
import com.example.SuppliersModule.dto.SupplierDto;
import java.util.List;
public interface SupplierService {
    SupplierDto createSupplierDto(SupplierDto supplierDto);
    SupplierDto getSupplierDtoById(int id);
    List<SupplierDto> getAllSupplierDto();
    SupplierDto updateSupplierDto(int id, SupplierDto supplierDto);
    String deleteSupplierDto(int id);
}
