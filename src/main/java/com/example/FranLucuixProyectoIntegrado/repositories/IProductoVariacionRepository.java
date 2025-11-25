package com.example.FranLucuixProyectoIntegrado.repositories;

import com.example.FranLucuixProyectoIntegrado.entities.ProductoVariacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IProductoVariacionRepository extends JpaRepository<ProductoVariacion, Integer> {

    List<ProductoVariacion> findByProductoIdProducto(int idProducto);
}
