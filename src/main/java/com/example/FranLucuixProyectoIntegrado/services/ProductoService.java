package com.example.FranLucuixProyectoIntegrado.services;

import com.example.FranLucuixProyectoIntegrado.DTOs.ProductoDTO;
import com.example.FranLucuixProyectoIntegrado.DTOs.ProductoVariacionDTO;
import com.example.FranLucuixProyectoIntegrado.entities.Categoria;
import com.example.FranLucuixProyectoIntegrado.entities.Producto;
import com.example.FranLucuixProyectoIntegrado.entities.ProductoVariacion;
import com.example.FranLucuixProyectoIntegrado.exceptions.ProductoNotFoundException;
import com.example.FranLucuixProyectoIntegrado.repositories.ICategoriaRepository;
import com.example.FranLucuixProyectoIntegrado.repositories.IProductoRepository;
import com.example.FranLucuixProyectoIntegrado.repositories.IProductoVariacionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private IProductoRepository productoRepository;

    @Autowired
    private ICategoriaRepository categoriaRepository;

    @Autowired
    private IProductoVariacionRepository productoVariacionRepository;

    @Autowired
    private DTOConverter dtoConverter;

    public List<ProductoDTO> buscarProductos(String query) {
        List<Producto> productos = productoRepository.findByNombreContainingIgnoreCase(query);
        List<ProductoDTO> productosDTO = new ArrayList<>();
        for (Producto p : productos) {
            productosDTO.add(dtoConverter.productoToDTO(p));
        }
        return productosDTO;
    }

    public List<ProductoDTO> findAll() {
        List<Producto> productos = productoRepository.findAll();
        List<ProductoDTO> productosDTO = new ArrayList<>();

        for (Producto p : productos) {
            productosDTO.add(dtoConverter.productoToDTO(p));
        }

        return productosDTO;
    }

    public ProductoDTO findById(int id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException("Product not found"));
        return dtoConverter.productoToDTO(producto);
    }

    @Transactional
    public ProductoDTO createProduct(ProductoDTO dto) {
        Producto producto = dtoConverter.productoToEntity(dto);

        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con id " + dto.getCategoriaId()));
        producto.setCategoria(categoria);

        Producto saved = productoRepository.save(producto);

        if (dto.getVariaciones() != null && !dto.getVariaciones().isEmpty()) {
            for (ProductoVariacionDTO varDTO : dto.getVariaciones()) {
                ProductoVariacion variacion = dtoConverter.variacionToEntity(varDTO);
                variacion.setProducto(saved);
                productoVariacionRepository.save(variacion);
            }
        }

        return dtoConverter.productoToDTO(saved);
    }

    @Transactional
    public ProductoDTO updateProduct(int id, ProductoDTO dto) {
        Producto existing = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException("Product not found"));

        existing.setNombre(dto.getNombre());
        existing.setPrecio(dto.getPrecio());
        existing.setPrecioRebaja(dto.getPrecioRebajado());
        existing.setStock(dto.getStock());
        existing.setDescripcion(dto.getDescripcion());
        existing.setDescripcionCorta(dto.getDescripcionCorta());
        existing.setImagenUrl(dto.getImagenUrl());

        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con id " + dto.getCategoriaId()));
        existing.setCategoria(categoria);

        existing.setDisponible(dto.isDisponible());
        existing.setDestacado(dto.isDestacado());

        if (dto.getVariaciones() != null) {
            productoVariacionRepository.deleteAll(existing.getVariaciones());
            existing.getVariaciones().clear();

            for (ProductoVariacionDTO varDTO : dto.getVariaciones()) {
                ProductoVariacion variacion = dtoConverter.variacionToEntity(varDTO);
                variacion.setProducto(existing);
                productoVariacionRepository.save(variacion);
                existing.getVariaciones().add(variacion);
            }
        }

        Producto updated = productoRepository.save(existing);
        return dtoConverter.productoToDTO(updated);
    }


    @Transactional
    public void deleteProduct(int id) {
        boolean exists = productoRepository.existsById(id);
        if (!exists) {
            throw new ProductoNotFoundException("Product not found");
        }
        productoRepository.deleteById(id);
    }


    public List<ProductoVariacionDTO> getVariacionesByProducto(int productoId) {
        List<ProductoVariacion> variaciones = productoVariacionRepository.findByProductoIdProducto(productoId);
        List<ProductoVariacionDTO> resultado = new ArrayList<>();

        for (ProductoVariacion v : variaciones) {
            resultado.add(dtoConverter.variacionToDTO(v));
        }

        return resultado;
    }

    public List<ProductoDTO> getProductosDisponibles() {
        List<Producto> disponibles = productoRepository.findByDisponibleTrue();
        List<ProductoDTO> resultado = new ArrayList<>();
        for (Producto p : disponibles) {
            resultado.add(dtoConverter.productoToDTO(p));
        }
        return resultado;
    }

    public List<ProductoDTO> getProductosDestacados() {
        List<Producto> destacados = productoRepository.findByDestacadoTrue();
        List<ProductoDTO> resultado = new ArrayList<>();
        for (Producto p : destacados) {
            resultado.add(dtoConverter.productoToDTO(p));
        }
        return resultado;
    }




    public Page<ProductoDTO> findByCategoriaIdPaginado(int categoriaId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        Page<Producto> productosPage = productoRepository.findByCategoria_IdCategoria(categoriaId, pageable);

        List<ProductoDTO> productosDTO = productosPage.getContent()
                .stream()
                .map(dtoConverter::productoToDTO)
                .toList();

        return new org.springframework.data.domain.PageImpl<>(productosDTO, pageable, productosPage.getTotalElements());
    }


}
