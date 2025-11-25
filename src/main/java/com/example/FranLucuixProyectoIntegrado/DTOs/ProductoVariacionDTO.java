package com.example.FranLucuixProyectoIntegrado.DTOs;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ProductoVariacionDTO {

    private int idVariacion;
    private int productoId;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(max = 100)
    private String nombre;

    @DecimalMin(value = "0.0", message = "El precio no puede ser negativo")
    private double precio;

    @DecimalMin(value = "0.0", message = "El precio rebajado no puede ser negativo")
    private double precioRebaja;

    @Min(value = 0, message = "El stock no puede ser negativo")
    private int stock;

    private String sku;
    private String imagenUrl;

    public ProductoVariacionDTO() {}

    public ProductoVariacionDTO(int idVariacion, int productoId, String nombre,
                                double precio, double precioRebaja, int stock,
                                String sku, String imagenUrl) {
        this.idVariacion = idVariacion;
        this.productoId = productoId;
        this.nombre = nombre;
        this.precio = precio;
        this.precioRebaja = precioRebaja;
        this.stock = stock;
        this.sku = sku;
        this.imagenUrl = imagenUrl;
    }

    public int getIdVariacion() { return idVariacion; }
    public void setIdVariacion(int idVariacion) { this.idVariacion = idVariacion; }

    public int getProductoId() { return productoId; }
    public void setProductoId(int productoId) { this.productoId = productoId; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public double getPrecioRebaja() { return precioRebaja; }
    public void setPrecioRebaja(double precioRebaja) { this.precioRebaja = precioRebaja; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }

    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }
}
