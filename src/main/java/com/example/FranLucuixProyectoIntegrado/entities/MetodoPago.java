/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.FranLucuixProyectoIntegrado.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.List;


@Entity
public class MetodoPago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idPago;

    private String tipo;

    private Boolean activo = true;

    @OneToMany(mappedBy = "metodoPago")
    private List<Pedido> pedidos;

    public MetodoPago(int idPago, String tipo) {
        this.idPago = idPago;
        this.tipo = tipo;
    }

    public MetodoPago(String tipo) {
        this.tipo = tipo;
    }

    public MetodoPago(int idPago) {
        this.idPago = idPago;
    }

    public MetodoPago() {}

    public int getIdPago() {
        return idPago;
    }

    public void setIdPago(int idPago) {
        this.idPago = idPago;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    @Override
    public int hashCode() {
        return 53 * 7 + this.idPago;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        final MetodoPago other = (MetodoPago) obj;
        return this.idPago == other.idPago;
    }
}



