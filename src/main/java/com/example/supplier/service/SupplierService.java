package com.example.supplier.service;
import com.example.supplier.dto.SupplierDto;
import java.util.List;
public interface SupplierService {
    SupplierDto createSupplierDto(SupplierDto supplierDto);
    SupplierDto getSupplierDtoById(int id);
    List<SupplierDto> getAllSupplierDto();
    SupplierDto updateSupplierDto(int id, SupplierDto supplierDto);
    String deleteSupplierDto(int id);
    SupplierDto patchSupplierDto(int id, SupplierDto supplierDto);
}
