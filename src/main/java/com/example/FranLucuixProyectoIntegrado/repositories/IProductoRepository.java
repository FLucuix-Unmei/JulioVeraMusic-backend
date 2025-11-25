/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.example.FranLucuixProyectoIntegrado.repositories;

import com.example.FranLucuixProyectoIntegrado.entities.Producto;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author francis
 */
public interface IProductoRepository extends JpaRepository<Producto, Integer> {

    List<Producto> findByPrecioRebajaGreaterThanOrderByPrecioRebajaAsc(double precioMinimo);
    List<Producto> findByNombreContainingIgnoreCase(String query);
    Page<Producto> findByCategoria_IdCategoria(int categoriaId, Pageable pageable);
    List<Producto> findByDestacadoTrue();
    List<Producto> findByDisponibleTrue();
}
