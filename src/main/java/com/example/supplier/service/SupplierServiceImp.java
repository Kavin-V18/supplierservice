package com.example.supplier.service;

import com.example.supplier.dto.SupplierDto;
import com.example.supplier.entity.Supplier;
import com.example.supplier.repository.SupplierRepository;
import com.example.supplier.util.SupplierMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@Slf4j
@RequiredArgsConstructor
public class SupplierServiceImp implements SupplierService{
    private final SupplierMapper supplierMapper;
    private final SupplierRepository supplierRepository;
    @Override
    public SupplierDto createSupplierDto(SupplierDto supplierDto) {
        Supplier entity = supplierMapper.toEntity(supplierDto); // DTO -> Entity
        Supplier savedEntity = supplierRepository.save(entity);
        return supplierMapper.toDto(savedEntity);
    }
    @Override
    public SupplierDto getSupplierDtoById(int id) {
        Supplier existing=supplierRepository.findById(id).orElseThrow(EntityNotFoundException::new);
             return supplierMapper.toDto(existing);

    }
    @Override
    public List<SupplierDto> getAllSupplierDto() {
                  return supplierRepository.findAll().stream().map(supplierMapper::toDto).toList();
    }
    @Override
    public SupplierDto updateSupplierDto(int id, SupplierDto supplierDto) {
              Supplier existing=supplierRepository.findById(id).orElseThrow(EntityNotFoundException::new);
              existing.setSupplierName(supplierDto.getSupplierName());
              existing.setContactEmail(supplierDto.getContactEmail());
              existing.setRating(supplierDto.getRating());
              existing.setSupplierCode(supplierDto.getSupplierCode());
              existing.setActive(supplierDto.getActive());
          Supplier updatedEntity=supplierRepository.save(existing);
          return  supplierMapper.toDto(updatedEntity);
    }
    @Override
    public String deleteSupplierDto(int id) {
        supplierRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        supplierRepository.deleteById(id);
       return "deleted successfully";
    }
    @Override
    public SupplierDto patchSupplierDto(int id, SupplierDto supplierDto) {

        Supplier existing = supplierRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);

        supplierMapper.updateEntityFromDto(supplierDto, existing);

        Supplier updatedSupplier = supplierRepository.save(existing);

        return supplierMapper.toDto(updatedSupplier);
    }
}
