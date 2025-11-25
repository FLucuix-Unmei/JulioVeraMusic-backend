package com.example.FranLucuixProyectoIntegrado.DTOs;

import jakarta.validation.constraints.Min;

public class CarritoProductoDTO {

    private Long id;

    private int idCarrito;
    private int idProducto;
    private Integer idVariacion;

    @Min(value = 1, message = "La cantidad debe ser al menos 1")
    private int cantidad;

    public CarritoProductoDTO() {}

    public CarritoProductoDTO(int idCarrito, int idProducto, Integer idVariacion, int cantidad) {
        this.idCarrito = idCarrito;
        this.idProducto = idProducto;
        this.idVariacion = idVariacion;
        this.cantidad = cantidad;
    }

    public CarritoProductoDTO(Long id, int idCarrito, int idProducto, Integer idVariacion, int cantidad) {
        this.id = id;
        this.idCarrito = idCarrito;
        this.idProducto = idProducto;
        this.idVariacion = idVariacion;
        this.cantidad = cantidad;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getIdCarrito() { return idCarrito; }
    public void setIdCarrito(int idCarrito) { this.idCarrito = idCarrito; }

    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }

    public Integer getIdVariacion() { return idVariacion; }
    public void setIdVariacion(Integer idVariacion) { this.idVariacion = idVariacion; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
}
