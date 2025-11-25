package com.example.FranLucuixProyectoIntegrado.DTOs;

public class ProductoValorAtributoDTO {

    private int id;

    private int productoId;
    private int valorAtributoId;

    public ProductoValorAtributoDTO() {}

    public ProductoValorAtributoDTO(int id, int productoId, int valorAtributoId) {
        this.id = id;
        this.productoId = productoId;
        this.valorAtributoId = valorAtributoId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getProductoId() {
        return productoId;
    }

    public void setProductoId(int productoId) {
        this.productoId = productoId;
    }

    public int getValorAtributoId() {
        return valorAtributoId;
    }

    public void setValorAtributoId(int valorAtributoId) {
        this.valorAtributoId = valorAtributoId;
    }
}
