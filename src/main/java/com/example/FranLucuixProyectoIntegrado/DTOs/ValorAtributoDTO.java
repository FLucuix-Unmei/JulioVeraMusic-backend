package com.example.FranLucuixProyectoIntegrado.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ValorAtributoDTO {

    private int idValor;

    @NotBlank(message = "El valor no puede estar vacío")
    @Size(max = 100)
    private String valor;

    private int atributoId;

    public ValorAtributoDTO() {}

    public ValorAtributoDTO(int idValor, String valor, int atributoId) {
        this.idValor = idValor;
        this.valor = valor;
        this.atributoId = atributoId;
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

    public int getAtributoId() {
        return atributoId;
    }

    public void setAtributoId(int atributoId) {
        this.atributoId = atributoId;
    }
}
