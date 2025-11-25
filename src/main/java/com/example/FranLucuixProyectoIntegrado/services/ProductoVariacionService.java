package com.example.FranLucuixProyectoIntegrado.services;

import com.example.FranLucuixProyectoIntegrado.DTOs.ProductoVariacionDTO;
import com.example.FranLucuixProyectoIntegrado.entities.Producto;
import com.example.FranLucuixProyectoIntegrado.entities.ProductoVariacion;
import com.example.FranLucuixProyectoIntegrado.exceptions.ProductoNotFoundException;
import com.example.FranLucuixProyectoIntegrado.repositories.IProductoRepository;
import com.example.FranLucuixProyectoIntegrado.repositories.IProductoVariacionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductoVariacionService {

    @Autowired
    private IProductoVariacionRepository variacionRepository;

    @Autowired
    private IProductoRepository productoRepository;

    @Autowired
    private DTOConverter dtoConverter;

    public List<ProductoVariacionDTO> findByProductoId(int productoId) {
        return variacionRepository.findByProductoIdProducto(productoId)
                .stream()
                .map(dtoConverter::variacionToDTO)
                .collect(Collectors.toList());
    }

    public ProductoVariacionDTO update(int id, ProductoVariacionDTO dto) {
        ProductoVariacion variacion = variacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Variación no encontrada"));

        variacion.setNombre(dto.getNombre());
        variacion.setPrecio(dto.getPrecio());
        variacion.setPrecioRebaja(dto.getPrecioRebaja());
        variacion.setStock(dto.getStock());
        variacion.setSku(dto.getSku());
        variacion.setImagenUrl(dto.getImagenUrl());

        return dtoConverter.variacionToDTO(variacionRepository.save(variacion));
    }


    public List<ProductoVariacionDTO> findAll() {
        return variacionRepository.findAll()
                .stream()
                .map(dtoConverter::variacionToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public ProductoVariacionDTO create(ProductoVariacionDTO dto) {
        Producto producto = productoRepository.findById(dto.getProductoId())
                .orElseThrow(() -> new ProductoNotFoundException("Producto no encontrado con id " + dto.getProductoId()));

        ProductoVariacion variacion = dtoConverter.variacionToEntity(dto);
        variacion.setProducto(producto);

        return dtoConverter.variacionToDTO(variacionRepository.save(variacion));
    }

    @Transactional
    public void delete(int idVariacion) {
        variacionRepository.deleteById(idVariacion);
    }
}
