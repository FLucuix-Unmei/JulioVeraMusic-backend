package com.example.FranLucuixProyectoIntegrado.entities;

import jakarta.persistence.*;

@Entity
public class ProductoVariacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idVariacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    private String nombre;
    private double precio;
    private double precioRebaja;
    private int stock;

    @Column(length = 100)
    private String sku;

    @Column(length = 255)
    private String imagenUrl;

    public ProductoVariacion() {
    }

    public ProductoVariacion(Integer idVariacion) {
        if (idVariacion != null) {
            this.idVariacion = idVariacion;
        }
    }

    public ProductoVariacion(int idVariacion, Producto producto, String nombre, double precio,
                             double precioRebaja, int stock, String sku, String imagenUrl) {
        this.idVariacion = idVariacion;
        this.producto = producto;
        this.nombre = nombre;
        this.precio = precio;
        this.precioRebaja = precioRebaja;
        this.stock = stock;
        this.sku = sku;
        this.imagenUrl = imagenUrl;
    }

    public int getIdVariacion() {
        return idVariacion;
    }

    public void setIdVariacion(int idVariacion) {
        this.idVariacion = idVariacion;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public double getPrecioRebaja() {
        return precioRebaja;
    }

    public void setPrecioRebaja(double precioRebaja) {
        this.precioRebaja = precioRebaja;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idVariacion);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ProductoVariacion)) return false;
        ProductoVariacion other = (ProductoVariacion) obj;
        return this.idVariacion == other.idVariacion;
    }
}
