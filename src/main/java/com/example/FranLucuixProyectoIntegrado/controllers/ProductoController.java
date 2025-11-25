package com.example.FranLucuixProyectoIntegrado.controllers;

import com.example.FranLucuixProyectoIntegrado.DTOs.ProductoDTO;
import com.example.FranLucuixProyectoIntegrado.DTOs.ProductoVariacionDTO;
import com.example.FranLucuixProyectoIntegrado.services.ProductoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    public List<ProductoDTO> getAllProductos() {
        return productoService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO> getProductById(@PathVariable int id) {
        return ResponseEntity.ok(productoService.findById(id));
    }

    @GetMapping("/categoria/{categoriaId}")
    public ResponseEntity<?> getProductosPorCategoria(
            @PathVariable int categoriaId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(productoService.findByCategoriaIdPaginado(categoriaId, page, size));
    }


    @GetMapping("/search")
    public ResponseEntity<List<ProductoDTO>> searchProductos(@RequestParam String query) {
        List<ProductoDTO> productos = productoService.buscarProductos(query);
        return ResponseEntity.ok(productos);
    }

    @PostMapping
    public ResponseEntity<ProductoDTO> createProduct(@RequestBody @Valid ProductoDTO dto) {
        ProductoDTO created = productoService.createProduct(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO> updateProduct(@PathVariable int id, @RequestBody @Valid ProductoDTO dto) {
        ProductoDTO updated = productoService.updateProduct(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable int id) {
        productoService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<ProductoDTO>> getProductosDisponibles() {
        List<ProductoDTO> disponibles = productoService.getProductosDisponibles();
        return ResponseEntity.ok(disponibles);
    }

    @GetMapping("/destacados")
    public ResponseEntity<List<ProductoDTO>> getProductosDestacados() {
        List<ProductoDTO> destacados = productoService.getProductosDestacados();
        return ResponseEntity.ok(destacados);
    }


    @GetMapping("/{id}/variaciones")
    public ResponseEntity<List<ProductoVariacionDTO>> getVariacionesByProducto(@PathVariable int id) {
        List<ProductoVariacionDTO> variaciones = productoService.getVariacionesByProducto(id);
        return ResponseEntity.ok(variaciones);
    }
}
