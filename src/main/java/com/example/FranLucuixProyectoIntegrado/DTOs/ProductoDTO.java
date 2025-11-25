package com.example.FranLucuixProyectoIntegrado.DTOs;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;

public class ProductoDTO {

    private int idProducto;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(max = 100)
    private String nombre;

    @DecimalMin(value = "0.0", message = "No puede ser menor que 0")
    private double precio;

    @DecimalMin(value = "0.0", message = "No puede ser menor que 0")
    private double precioRebajado;

    @Min(value = 0, message = "No puede ser menor que 0")
    private int stock;

    private String descripcionCorta;
    private String descripcion;
    private String imagenUrl;

    private boolean disponible;
    private boolean destacado;

    private int categoriaId;

    private List<ProductoVariacionDTO> variaciones;

    public ProductoDTO() {
        this.disponible=false;
        this.destacado=false;
    }

    public ProductoDTO(int idProducto, String nombre, double precio, double precioRebajado, int stock,
                       String descripcionCorta, String descripcion, String imagenUrl, int categoriaId, boolean disponible, boolean destacado) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.precio = precio;
        this.precioRebajado = precioRebajado;
        this.stock = stock;
        this.descripcionCorta = descripcionCorta;
        this.descripcion = descripcion;
        this.imagenUrl = imagenUrl;
        this.categoriaId = categoriaId;
        this.disponible=disponible;
        this.destacado=destacado;
    }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    public boolean isDestacado() { return destacado; }
    public void setDestacado(boolean destacado) { this.destacado = destacado; }


    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public double getPrecioRebajado() { return precioRebajado; }
    public void setPrecioRebajado(double precioRebajado) { this.precioRebajado = precioRebajado; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public String getDescripcionCorta() { return descripcionCorta; }
    public void setDescripcionCorta(String descripcionCorta) { this.descripcionCorta = descripcionCorta; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }

    public int getCategoriaId() { return categoriaId; }
    public void setCategoriaId(int categoriaId) { this.categoriaId = categoriaId; }

    public List<ProductoVariacionDTO> getVariaciones() { return variaciones; }
    public void setVariaciones(List<ProductoVariacionDTO> variaciones) { this.variaciones = variaciones; }
}
