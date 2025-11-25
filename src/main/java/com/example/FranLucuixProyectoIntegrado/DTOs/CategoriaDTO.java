package com.example.FranLucuixProyectoIntegrado.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CategoriaDTO {

    private int idCategoria;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(max = 100)
    private String nombre;

    private String imagenUrl;

    private Integer padreId;

    public CategoriaDTO() {}

    public CategoriaDTO(int idCategoria, String nombre, String imagenUrl, Integer padreId) {
        this.idCategoria = idCategoria;
        this.nombre = nombre;
        this.imagenUrl = imagenUrl;
        this.padreId = padreId;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public Integer getPadreId() {
        return padreId;
    }

    public void setPadreId(Integer padreId) {
        this.padreId = padreId;
    }
}
