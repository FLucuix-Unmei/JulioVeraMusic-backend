package com.example.FranLucuixProyectoIntegrado.services;

import com.example.FranLucuixProyectoIntegrado.DTOs.AtributoDTO;
import com.example.FranLucuixProyectoIntegrado.entities.Atributo;
import com.example.FranLucuixProyectoIntegrado.repositories.IAtributoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AtributoService {

    @Autowired
    private IAtributoRepository atributoRepository;

    @Autowired
    private DTOConverter dtoConverter;

    public List<AtributoDTO> findAll() {
        List<Atributo> atributos = atributoRepository.findAll();
        List<AtributoDTO> atributosDTO = new ArrayList<>();
        for (Atributo a : atributos) {
            atributosDTO.add(dtoConverter.atributoToDTO(a));
        }
        return atributosDTO;
    }

    public AtributoDTO findById(int id) {
        Atributo atributo = atributoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Atributo no encontrado"));
        return dtoConverter.atributoToDTO(atributo);
    }

    @Transactional
    public AtributoDTO create(AtributoDTO dto) {
        Atributo atributo = dtoConverter.atributoToEntity(dto);
        return dtoConverter.atributoToDTO(atributoRepository.save(atributo));
    }

    @Transactional
    public AtributoDTO update(int id, AtributoDTO dto) {
        Atributo existing = atributoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Atributo no encontrado"));

        existing.setNombre(dto.getNombre());

        return dtoConverter.atributoToDTO(atributoRepository.save(existing));
    }

    @Transactional
    public void delete(int id) {
        if (!atributoRepository.existsById(id)) {
            throw new RuntimeException("Atributo no encontrado");
        }
        atributoRepository.deleteById(id);
    }
}
