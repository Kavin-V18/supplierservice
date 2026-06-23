package com.example.SuppliersModule.controller;

import com.example.SuppliersModule.dto.SupplierDto;
import com.example.SuppliersModule.service.SupplierService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/supplier")
public class SupplierController {
    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService){
        this.supplierService=supplierService;
    }
    @GetMapping()
    public List<SupplierDto> getSuppliers() {
        return supplierService.getAllSupplierDto();
    }
    @PostMapping()
    public  String createSupplier(@Valid @RequestBody SupplierDto supplierDto){
         supplierService.createSupplierDto(supplierDto);
         return  "user Created Successfully";
    }
    @GetMapping("/{id}")
    public SupplierDto getSuppliersById(@PathVariable int id){
        return supplierService.getSupplierDtoById(id);
    }
    @PostMapping("/{id}")
    public SupplierDto updateSuppliers(@PathVariable int id,@Valid @RequestBody SupplierDto customer){
        return  supplierService.updateSupplierDto(id, customer);
    }
    @DeleteMapping("/{id}")
    public String deleteSuppliers(@PathVariable int id){
        return supplierService.deleteSupplierDto(id);
    }
}
