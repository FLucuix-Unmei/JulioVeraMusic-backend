package com.example.FranLucuixProyectoIntegrado.services;

import com.example.FranLucuixProyectoIntegrado.DTOs.ProductoValorAtributoDTO;
import com.example.FranLucuixProyectoIntegrado.entities.ProductoValorAtributo;
import com.example.FranLucuixProyectoIntegrado.repositories.IProductoValorAtributoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoValorAtributoService {

    @Autowired
    private IProductoValorAtributoRepository repo;

    @Autowired
    private DTOConverter dtoConverter;

    public List<ProductoValorAtributoDTO> findAll() {
        List<ProductoValorAtributo> lista = repo.findAll();
        List<ProductoValorAtributoDTO> listaDTO = new ArrayList<>();
        for (ProductoValorAtributo pva : lista) {
            listaDTO.add(dtoConverter.productoValorAtributoToDTO(pva));
        }
        return listaDTO;
    }

    public ProductoValorAtributoDTO findById(int id) {
        ProductoValorAtributo pva = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Relación Producto-Valor no encontrada"));
        return dtoConverter.productoValorAtributoToDTO(pva);
    }

    @Transactional
    public ProductoValorAtributoDTO create(ProductoValorAtributoDTO dto) {
        ProductoValorAtributo pva = dtoConverter.productoValorAtributoToEntity(dto);
        return dtoConverter.productoValorAtributoToDTO(repo.save(pva));
    }

    @Transactional
    public void delete(int id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Relación Producto-Valor no encontrada");
        }
        repo.deleteById(id);
    }
}
