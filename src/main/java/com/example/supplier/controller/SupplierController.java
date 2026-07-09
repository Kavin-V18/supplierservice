package com.example.supplier.controller;

import com.example.supplier.dto.SupplierDto;
import com.example.supplier.service.SupplierService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@Slf4j
@RequestMapping("/suppliers")
@RequiredArgsConstructor
public class SupplierController {

    private final SupplierService supplierService;
    @GetMapping()
    public List<SupplierDto> getSuppliers() {
        return supplierService.getAllSupplierDto();
    }
    @PostMapping()
    public  String createSupplier(@Valid @RequestBody SupplierDto supplierDto){
         supplierService.createSupplierDto(supplierDto);
         return  "Supplier Created Successfully";
    }
    @GetMapping("/{id}")
    public SupplierDto getSuppliersById(@PathVariable int id){
        return supplierService.getSupplierDtoById(id);
    }
    @PutMapping("/{id}")
    public SupplierDto updateSuppliers(@PathVariable int id,@Valid @RequestBody SupplierDto customer){
        return  supplierService.updateSupplierDto(id, customer);
    }
    @DeleteMapping("/{id}")
    public String deleteSuppliers(@PathVariable int id){
         supplierService.deleteSupplierDto(id);
         return "supplier Deleted Successfully";
    }
    @PatchMapping("/{id}")
    public SupplierDto patchSupplier(@PathVariable int id,
                                     @RequestBody SupplierDto supplierDto) {
        return supplierService.patchSupplierDto(id, supplierDto);
    }
}
