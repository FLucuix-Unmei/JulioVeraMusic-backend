package com.example.FranLucuixProyectoIntegrado.controllers;

import com.example.FranLucuixProyectoIntegrado.DTOs.ProductoValorAtributoDTO;
import com.example.FranLucuixProyectoIntegrado.services.ProductoValorAtributoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/producto-valores")
public class ProductoValorAtributoController {

    @Autowired
    private ProductoValorAtributoService service;

    @GetMapping
    public ResponseEntity<List<ProductoValorAtributoDTO>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoValorAtributoDTO> getById(@PathVariable int id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<ProductoValorAtributoDTO> create(@RequestBody @Valid ProductoValorAtributoDTO dto) {
        ProductoValorAtributoDTO created = service.create(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
