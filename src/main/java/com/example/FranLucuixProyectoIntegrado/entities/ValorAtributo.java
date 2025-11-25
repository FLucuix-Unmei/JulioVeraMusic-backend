package com.example.FranLucuixProyectoIntegrado.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class ValorAtributo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idValor;

    @Column(nullable = false, length = 100)
    private String valor; // Ej: "XL", "Rojo"

    @ManyToOne
    @JoinColumn(name = "atributo_id")
    private Atributo atributo;

    @OneToMany(mappedBy = "valorAtributo")
    private List<ProductoValorAtributo> productos;

    public ValorAtributo() {}

    public ValorAtributo(String valor, Atributo atributo) {
        this.valor = valor;
        this.atributo = atributo;
    }

    public int getIdValor() {
        return idValor;
    }

    public void setIdValor(int idValor) {
        this.idValor = idValor;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public Atributo getAtributo() {
        return atributo;
    }

    public void setAtributo(Atributo atributo) {
        this.atributo = atributo;
    }

    public List<ProductoValorAtributo> getProductos() {
        return productos;
    }

    public void setProductos(List<ProductoValorAtributo> productos) {
        this.productos = productos;
    }
}
