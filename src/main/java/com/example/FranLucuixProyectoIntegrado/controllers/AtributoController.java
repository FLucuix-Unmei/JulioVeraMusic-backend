package com.example.FranLucuixProyectoIntegrado.controllers;

import com.example.FranLucuixProyectoIntegrado.DTOs.AtributoDTO;
import com.example.FranLucuixProyectoIntegrado.services.AtributoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/atributos")
public class AtributoController {

    @Autowired
    private AtributoService atributoService;

    @GetMapping
    public ResponseEntity<List<AtributoDTO>> getAllAtributos() {
        return ResponseEntity.ok(atributoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AtributoDTO> getAtributoById(@PathVariable int id) {
        return ResponseEntity.ok(atributoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<AtributoDTO> createAtributo(@RequestBody @Valid AtributoDTO dto) {
        AtributoDTO created = atributoService.create(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AtributoDTO> updateAtributo(@PathVariable int id, @RequestBody @Valid AtributoDTO dto) {
        AtributoDTO updated = atributoService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAtributo(@PathVariable int id) {
        atributoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
