package com.example.FranLucuixProyectoIntegrado.services;

import com.example.FranLucuixProyectoIntegrado.DTOs.CategoriaDTO;
import com.example.FranLucuixProyectoIntegrado.entities.Categoria;
import com.example.FranLucuixProyectoIntegrado.repositories.ICategoriaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private ICategoriaRepository categoriaRepository;

    @Autowired
    private DTOConverter dtoConverter;

    public List<CategoriaDTO> findAll() {
        List<Categoria> categorias = categoriaRepository.findAll();
        List<CategoriaDTO> categoriasDTO = new ArrayList<>();
        for (Categoria c : categorias) {
            categoriasDTO.add(dtoConverter.categoriaToDTO(c));
        }
        return categoriasDTO;
    }

    public CategoriaDTO findById(int id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        return dtoConverter.categoriaToDTO(categoria);
    }

    @Transactional
    public CategoriaDTO create(CategoriaDTO dto) {
        Categoria categoria = dtoConverter.categoriaToEntity(dto);
        return dtoConverter.categoriaToDTO(categoriaRepository.save(categoria));
    }

    @Transactional
    public CategoriaDTO update(int id, CategoriaDTO dto) {
        Categoria existing = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        existing.setNombre(dto.getNombre());
        existing.setImagenUrl(dto.getImagenUrl());

        return dtoConverter.categoriaToDTO(categoriaRepository.save(existing));
    }

    @Transactional
    public void delete(int id) {
        if (!categoriaRepository.existsById(id)) {
            throw new RuntimeException("Categoría no encontrada");
        }
        categoriaRepository.deleteById(id);
    }
}
