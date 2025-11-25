package com.example.FranLucuixProyectoIntegrado.DTOs;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;

public class DetallePedidoDTO {

    private Integer idPedido;
    private int idProducto;

    @Min(value = 1, message = "La cantidad debe ser al menos 1")
    private int cantidad;

    @DecimalMin(value = "0.0", message = "El precio unitario debe ser mayor o igual a 0")
    private double precioUnitario;

    public DetallePedidoDTO() {}

    public DetallePedidoDTO(Integer idPedido, int idProducto, int cantidad, double precioUnitario) {
        this.idPedido = idPedido;
        this.idProducto = idProducto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public Integer getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Integer idPedido) {
        this.idPedido = idPedido;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }
}
