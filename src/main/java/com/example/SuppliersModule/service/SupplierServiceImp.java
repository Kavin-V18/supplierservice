package com.example.SuppliersModule.service;

import com.example.SuppliersModule.dto.SupplierDto;
import com.example.SuppliersModule.entity.Supplier;
import com.example.SuppliersModule.repository.SupplierRepository;
import com.example.SuppliersModule.util.SupplierMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@Slf4j
public class SupplierServiceImp implements SupplierService{
    private final SupplierMapper supplierMapper;
    private final SupplierRepository supplierRepository;
    public SupplierServiceImp(SupplierMapper supplierMapper, SupplierRepository supplierRepository) {
        this.supplierMapper = supplierMapper;
        this.supplierRepository = supplierRepository;
    }
    @Override
    public SupplierDto createSupplierDto(SupplierDto supplierDto) {
        Supplier entity = supplierMapper.toEntity(supplierDto); // DTO -> Entity
        Supplier savedEntity = supplierRepository.save(entity);
        System.out.println("saved entity**********"+savedEntity);
        return supplierMapper.toDto(savedEntity);
    }
    @Override
    public SupplierDto getSupplierDtoById(int id) {
        Supplier existing=supplierRepository.findById(id).orElseThrow(()->new EntityNotFoundException("No data present in this id"));
        System.out.println("*********existing***********"+existing);
        System.out.println(".................**************"+ supplierMapper.toDto(existing));
             SupplierDto supplierDtos= supplierMapper.toDto(existing);
        System.out.println("*************service ***************"+supplierDtos.getSupplier_name());
             return  supplierDtos;
    }
    @Override
    public List<SupplierDto> getAllSupplierDto() {
                  return supplierRepository.findAll().stream().map(supplierMapper::toDto).toList();
    }
    @Override
    public SupplierDto updateSupplierDto(int id, SupplierDto supplierDto) {
              Supplier existing=supplierRepository.findById(id).orElseThrow(()->new EntityNotFoundException());
              existing.setSupplier_name(supplierDto.getSupplier_name());
              existing.setContact_email(supplierDto.getContact_email());
              existing.setRating(supplierDto.getRating());
              existing.setSupplier_code(supplierDto.getSupplier_code());
              existing.set_active(supplierDto.is_active());
          Supplier updatedEntity=supplierRepository.save(existing);
          return  supplierMapper.toDto(updatedEntity);
    }
    @Override
    public String deleteSupplierDto(int id) {
        Supplier existing=supplierRepository.findById(id).orElseThrow(()->new EntityNotFoundException());
        supplierRepository.deleteById(id);
       return "deleted successfully";
    }
}
