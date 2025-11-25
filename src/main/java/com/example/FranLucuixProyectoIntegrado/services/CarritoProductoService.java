package com.example.FranLucuixProyectoIntegrado.services;

import com.example.FranLucuixProyectoIntegrado.DTOs.CarritoProductoDTO;
import com.example.FranLucuixProyectoIntegrado.entities.CarritoProducto;
import com.example.FranLucuixProyectoIntegrado.repositories.ICarritoProductoRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarritoProductoService {

    @Autowired
    private ICarritoProductoRepository carritoProductoRepository;

    @Autowired
    private DTOConverter dtoConverter;

    public List<CarritoProductoDTO> findAll() {
        List<CarritoProducto> cps = carritoProductoRepository.findAll();
        List<CarritoProductoDTO> cpsDTO = new ArrayList<>();
        for (CarritoProducto cp : cps) {
            cpsDTO.add(dtoConverter.carritoProductoToDTO(cp));
        }
        return cpsDTO;
    }

    public CarritoProductoDTO findById(Long id) {
        CarritoProducto cp = carritoProductoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Producto no encontrado en el carrito"));
        return dtoConverter.carritoProductoToDTO(cp);
    }

    @Transactional
    public CarritoProductoDTO addCarritoProducto(CarritoProductoDTO dto) {
        CarritoProducto existente = carritoProductoRepository
                .findByCarritoIdCarritoAndProductoIdProductoAndVariacionIdVariacion(
                        dto.getIdCarrito(),
                        dto.getIdProducto(),
                        dto.getIdVariacion()
                );

        if (existente != null) {
            existente.setCantidad(existente.getCantidad() + dto.getCantidad());
            CarritoProducto actualizado = carritoProductoRepository.save(existente);
            return dtoConverter.carritoProductoToDTO(actualizado);
        } else {
            CarritoProducto nuevo = dtoConverter.carritoProductoToEntity(dto);
            CarritoProducto guardado = carritoProductoRepository.save(nuevo);
            return dtoConverter.carritoProductoToDTO(guardado);
        }
    }

    @Transactional
    public CarritoProductoDTO editCarritoProducto(CarritoProductoDTO dto) {
        CarritoProducto existente = carritoProductoRepository.findById(dto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Producto no encontrado en el carrito"));
        existente.setCantidad(dto.getCantidad());
        CarritoProducto actualizado = carritoProductoRepository.save(existente);
        return dtoConverter.carritoProductoToDTO(actualizado);
    }

    @Transactional
    public void deleteCarritoProducto(Long id) {
        if (!carritoProductoRepository.existsById(id)) {
            throw new EntityNotFoundException("Producto no encontrado en el carrito");
        }
        carritoProductoRepository.deleteById(id);
    }
}
