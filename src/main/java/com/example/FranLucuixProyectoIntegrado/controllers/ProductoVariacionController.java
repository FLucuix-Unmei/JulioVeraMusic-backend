package com.example.FranLucuixProyectoIntegrado.controllers;

import com.example.FranLucuixProyectoIntegrado.DTOs.ProductoVariacionDTO;
import com.example.FranLucuixProyectoIntegrado.services.ProductoVariacionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/variaciones")
public class ProductoVariacionController {

    @Autowired
    private ProductoVariacionService variacionService;

    @GetMapping
    public ResponseEntity<List<ProductoVariacionDTO>> getAllVariaciones() {
        try {
            List<ProductoVariacionDTO> variaciones = variacionService.findAll();
            return ResponseEntity.ok(variaciones);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Collections.emptyList());
        }
    }

    @GetMapping("/producto/{productoId}")
    public ResponseEntity<List<ProductoVariacionDTO>> getVariacionesByProducto(@PathVariable int productoId) {
        try {
            List<ProductoVariacionDTO> variaciones = variacionService.findByProductoId(productoId);
            return ResponseEntity.ok(variaciones);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Collections.emptyList());
        }
    }

    @PostMapping
    public ResponseEntity<ProductoVariacionDTO> createVariacion(@RequestBody @Valid ProductoVariacionDTO dto) {
        ProductoVariacionDTO created = variacionService.create(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoVariacionDTO> updateVariacion(@PathVariable int id,
                                                                @RequestBody @Valid ProductoVariacionDTO dto) {
        try {
            ProductoVariacionDTO updated = variacionService.update(id, dto);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVariacion(@PathVariable int id) {
        variacionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
