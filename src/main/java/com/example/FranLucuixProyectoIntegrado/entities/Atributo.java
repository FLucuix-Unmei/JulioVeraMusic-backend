package com.example.FranLucuixProyectoIntegrado.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Atributo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idAtributo;

    @Column(nullable = false, unique = true, length = 100)
    private String nombre; // Ej: "Talla", "Color"

    @OneToMany(mappedBy = "atributo")
    private List<ValorAtributo> valores;

    public Atributo() {}

    public Atributo(String nombre) {
        this.nombre = nombre;
    }

    public int getIdAtributo() {
        return idAtributo;
    }

    public void setIdAtributo(int idAtributo) {
        this.idAtributo = idAtributo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<ValorAtributo> getValores() {
        return valores;
    }

    public void setValores(List<ValorAtributo> valores) {
        this.valores = valores;
    }
}
