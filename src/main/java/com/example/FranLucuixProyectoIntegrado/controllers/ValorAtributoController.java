package com.example.FranLucuixProyectoIntegrado.controllers;

import com.example.FranLucuixProyectoIntegrado.DTOs.ValorAtributoDTO;
import com.example.FranLucuixProyectoIntegrado.services.ValorAtributoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/valores")
public class ValorAtributoController {

    @Autowired
    private ValorAtributoService valorAtributoService;

    @GetMapping
    public ResponseEntity<List<ValorAtributoDTO>> getAllValores() {
        return ResponseEntity.ok(valorAtributoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ValorAtributoDTO> getValorById(@PathVariable int id) {
        return ResponseEntity.ok(valorAtributoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<ValorAtributoDTO> createValor(@RequestBody @Valid ValorAtributoDTO dto) {
        ValorAtributoDTO created = valorAtributoService.create(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ValorAtributoDTO> updateValor(@PathVariable int id, @RequestBody @Valid ValorAtributoDTO dto) {
        ValorAtributoDTO updated = valorAtributoService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteValor(@PathVariable int id) {
        valorAtributoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
