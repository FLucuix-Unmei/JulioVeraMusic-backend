package com.example.FranLucuixProyectoIntegrado.repositories;

import com.example.FranLucuixProyectoIntegrado.entities.CarritoProducto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ICarritoProductoRepository extends JpaRepository<CarritoProducto, Long> {
    List<CarritoProducto> findByCarritoIdCarrito(int idCarrito);

    CarritoProducto findByCarritoIdCarritoAndProductoIdProductoAndVariacionIdVariacion(int idCarrito, int idProducto, Integer idVariacion);
}
