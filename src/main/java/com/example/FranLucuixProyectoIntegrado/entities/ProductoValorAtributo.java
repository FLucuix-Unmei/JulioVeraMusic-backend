package com.example.FranLucuixProyectoIntegrado.entities;

import jakarta.persistence.*;

@Entity
public class ProductoValorAtributo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "producto_id")
    private Producto producto;

    @ManyToOne
    @JoinColumn(name = "valor_atributo_id")
    private ValorAtributo valorAtributo;

    public ProductoValorAtributo() {}

    public ProductoValorAtributo(Producto producto, ValorAtributo valorAtributo) {
        this.producto = producto;
        this.valorAtributo = valorAtributo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public ValorAtributo getValorAtributo() {
        return valorAtributo;
    }

    public void setValorAtributo(ValorAtributo valorAtributo) {
        this.valorAtributo = valorAtributo;
    }
}
