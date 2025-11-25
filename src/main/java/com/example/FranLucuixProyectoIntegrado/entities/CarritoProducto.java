package com.example.FranLucuixProyectoIntegrado.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "carrito_producto")
public class CarritoProducto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_carrito_producto")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_carrito", nullable = false,
            foreignKey = @ForeignKey(name = "fk_carritoproducto_carrito"))
    private Carrito carrito;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_producto", nullable = false,
            foreignKey = @ForeignKey(name = "fk_carritoproducto_producto"))
    private Producto producto;

    @ManyToOne(optional = true)
    @JoinColumn(name = "id_variacion", nullable = true,
            foreignKey = @ForeignKey(name = "fk_carritoproducto_variacion"))
    private ProductoVariacion variacion;

    @Column(name = "cantidad", nullable = false)
    private int cantidad;

    public CarritoProducto() {}

    public CarritoProducto(Carrito carrito, Producto producto, ProductoVariacion variacion, int cantidad) {
        this.carrito = carrito;
        this.producto = producto;
        this.variacion = variacion;
        this.cantidad = cantidad;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Carrito getCarrito() { return carrito; }
    public void setCarrito(Carrito carrito) { this.carrito = carrito; }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }

    public ProductoVariacion getVariacion() { return variacion; }
    public void setVariacion(ProductoVariacion variacion) { this.variacion = variacion; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
}
