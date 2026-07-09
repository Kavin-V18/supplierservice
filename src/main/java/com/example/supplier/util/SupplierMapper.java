package com.example.supplier.util;

import com.example.supplier.dto.SupplierDto;
import com.example.supplier.entity.Supplier;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
@Component
@Slf4j
public class SupplierMapper {

    public SupplierDto toDto(Supplier supplier) {
        if (supplier == null) return null;

        return SupplierDto.builder().supplierName(supplier.getSupplierName()).
                supplierCode(supplier.getSupplierCode()).
                gstNumber(supplier.getGstNumber())
                .contactEmail(supplier.getContactEmail()).
                rating(supplier.getRating()).
                createdBy(supplier.getCreatedBy())
                .createdAt(supplier.getCreatedAt()).
                active(supplier.getActive()).
                lastModifiedBy(supplier.getLastModifiedBy()).
                lastModifiedAt(supplier.getLastModifiedAt()).
                build();
    }
    public Supplier toEntity(SupplierDto dto) {
        if (dto == null) return null;
        Supplier supplier = new Supplier();
        supplier.setSupplierName(dto.getSupplierName());
        supplier.setSupplierName(dto.getSupplierName());
        supplier.setRating(dto.getRating());
        supplier.setContactEmail(dto.getContactEmail());
        supplier.setGstNumber(dto.getGstNumber());
        supplier.setActive(dto.getActive());
        supplier.setSupplierCode(dto.getSupplierCode());
        return supplier;
    }
    public void updateEntityFromDto(SupplierDto dto, Supplier supplier) {
        if (dto.getSupplierName() != null) {
            supplier.setSupplierName(dto.getSupplierName());
        }
        if (dto.getSupplierCode() != null) {
            supplier.setSupplierCode(dto.getSupplierCode());
        }
        if (dto.getGstNumber() != null) {
            supplier.setGstNumber(dto.getGstNumber());
        }
        if (dto.getContactEmail() != null) {
            supplier.setContactEmail(dto.getContactEmail());
        }
        if (dto.getRating() != null) {
            supplier.setRating(dto.getRating());
        }
        if (dto.getActive() != null) {
            supplier.setActive(dto.getActive());
        }
    }
}
