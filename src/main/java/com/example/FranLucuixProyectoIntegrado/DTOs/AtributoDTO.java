package com.example.FranLucuixProyectoIntegrado.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AtributoDTO {

    private int idAtributo;

    @NotBlank(message = "El nombre del atributo no puede estar vacío")
    @Size(max = 100)
    private String nombre;

    public AtributoDTO() {}

    public AtributoDTO(int idAtributo, String nombre) {
        this.idAtributo = idAtributo;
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
}
