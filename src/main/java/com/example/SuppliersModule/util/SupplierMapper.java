package com.example.SuppliersModule.util;

import com.example.SuppliersModule.dto.SupplierDto;
import com.example.SuppliersModule.entity.Supplier;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class SupplierMapper {

    public SupplierDto toDto(Supplier supplier) {
        if (supplier == null) return null;

        System.out.println("supplier*************"+supplier.getSupplier_name());

        return SupplierDto.builder().supplier_name(supplier.getSupplier_name()).
                supplier_code(supplier.getSupplier_code()).
                id(supplier.getId()).
                gst_number(supplier.getGst_number())
                .contact_email(supplier.getContact_email()).
                rating(supplier.getRating()).
                Created_by(supplier.getCreated_by())
                .created_at(supplier.getCreated_at()).
                is_active(supplier.is_active()).
                last_modified_by(supplier.getLast_modified_by()).
                last_modified_at(supplier.getLast_modified_at()).
                build();
    }
    public Supplier toEntity(SupplierDto dto) {
        if (dto == null) return null;
        Supplier supplier = new Supplier();
        supplier.setId(dto.getId());
        supplier.setSupplier_name(dto.getSupplier_name());
        supplier.setSupplier_code(dto.getSupplier_code());
        supplier.setRating(dto.getRating());
        supplier.setContact_email(dto.getContact_email());
        supplier.setGst_number(dto.getGst_number());
        supplier.set_active(dto.is_active());
        return supplier;
    }
}
