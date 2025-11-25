package com.example.FranLucuixProyectoIntegrado.controllers;

import com.example.FranLucuixProyectoIntegrado.DTOs.CarritoProductoDTO;
import com.example.FranLucuixProyectoIntegrado.services.CarritoProductoService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carritoProductos")
public class CarritoProductoController {

    @Autowired
    private CarritoProductoService carritoProductoService;

    @GetMapping
    public List<CarritoProductoDTO> getAllCarritoProductos() {
        return carritoProductoService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CarritoProductoDTO> getById(@PathVariable Long id) {
        CarritoProductoDTO dto = carritoProductoService.findById(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<CarritoProductoDTO> addCarritoProducto(@RequestBody @Valid CarritoProductoDTO dto) {
        CarritoProductoDTO creado = carritoProductoService.addCarritoProducto(dto);
        return new ResponseEntity<>(creado, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCarritoProducto(
            @PathVariable Long id,
            @RequestBody @Valid CarritoProductoDTO dto) {

        if (dto.getId() == null || !dto.getId().equals(id)) {
            return ResponseEntity.badRequest().body("El id del path y del cuerpo no coinciden.");
        }

        try {
            CarritoProductoDTO updated = carritoProductoService.editCarritoProducto(dto);
            return ResponseEntity.ok(updated);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno al actualizar el carrito.");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCarritoProducto(@PathVariable Long id) {
        carritoProductoService.deleteCarritoProducto(id);
        return ResponseEntity.noContent().build();
    }
}
