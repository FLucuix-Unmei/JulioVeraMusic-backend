package com.example.FranLucuixProyectoIntegrado.services;

import com.example.FranLucuixProyectoIntegrado.DTOs.ValorAtributoDTO;
import com.example.FranLucuixProyectoIntegrado.entities.ValorAtributo;
import com.example.FranLucuixProyectoIntegrado.repositories.IValorAtributoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ValorAtributoService {

    @Autowired
    private IValorAtributoRepository valorAtributoRepository;

    @Autowired
    private DTOConverter dtoConverter;

    public List<ValorAtributoDTO> findAll() {
        List<ValorAtributo> valores = valorAtributoRepository.findAll();
        List<ValorAtributoDTO> valoresDTO = new ArrayList<>();
        for (ValorAtributo v : valores) {
            valoresDTO.add(dtoConverter.valorAtributoToDTO(v));
        }
        return valoresDTO;
    }

    public ValorAtributoDTO findById(int id) {
        ValorAtributo valor = valorAtributoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Valor de atributo no encontrado"));
        return dtoConverter.valorAtributoToDTO(valor);
    }

    @Transactional
    public ValorAtributoDTO create(ValorAtributoDTO dto) {
        ValorAtributo valor = dtoConverter.valorAtributoToEntity(dto);
        return dtoConverter.valorAtributoToDTO(valorAtributoRepository.save(valor));
    }

    @Transactional
    public ValorAtributoDTO update(int id, ValorAtributoDTO dto) {
        ValorAtributo existing = valorAtributoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Valor de atributo no encontrado"));

        existing.setValor(dto.getValor());

        return dtoConverter.valorAtributoToDTO(valorAtributoRepository.save(existing));
    }

    @Transactional
    public void delete(int id) {
        if (!valorAtributoRepository.existsById(id)) {
            throw new RuntimeException("Valor de atributo no encontrado");
        }
        valorAtributoRepository.deleteById(id);
    }
}
