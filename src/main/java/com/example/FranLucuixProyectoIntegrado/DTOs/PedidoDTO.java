package com.example.FranLucuixProyectoIntegrado.DTOs;

import com.example.FranLucuixProyectoIntegrado.DTOs.DetallePedidoDTO;

import java.time.LocalDate;
import java.util.List;

public class PedidoDTO {

    private int idPedido;
    private int idUsuario;
    private int idPago;
    private LocalDate fechaPedido;
    private double total;
    private String estado;
    private String direccion;
    private LocalDate fechaEntrega;

    private List<DetallePedidoDTO> detalles;

    public PedidoDTO() {}

    public PedidoDTO(int idPedido, int idUsuario, int idPago, LocalDate fechaPedido,
                     double total, String estado, String direccion,
                     LocalDate fechaEntrega, List<DetallePedidoDTO> detalles) {
        this.idPedido = idPedido;
        this.idUsuario = idUsuario;
        this.idPago = idPago;
        this.fechaPedido = fechaPedido;
        this.total = total;
        this.estado = estado;
        this.direccion = direccion;
        this.fechaEntrega = fechaEntrega;
        this.detalles = detalles;
    }

    public int getIdPedido() { return idPedido; }
    public void setIdPedido(int idPedido) { this.idPedido = idPedido; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public int getIdPago() { return idPago; }
    public void setIdPago(int idPago) { this.idPago = idPago; }

    public LocalDate getFechaPedido() { return fechaPedido; }
    public void setFechaPedido(LocalDate fechaPedido) { this.fechaPedido = fechaPedido; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public LocalDate getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(LocalDate fechaEntrega) { this.fechaEntrega = fechaEntrega; }

    public List<DetallePedidoDTO> getDetalles() { return detalles; }
    public void setDetalles(List<DetallePedidoDTO> detalles) { this.detalles = detalles; }
}
