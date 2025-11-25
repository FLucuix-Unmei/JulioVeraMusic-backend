package com.example.FranLucuixProyectoIntegrado.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idProducto;

    private String nombre;
    private double precio;
    private double precioRebaja;
    private int stock;

    @Column(length = 500)
    private String descripcionCorta;

    @Lob
    private String descripcion;

    private String imagenUrl;

    private boolean disponible;
    private boolean destacado;

    @ManyToOne
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;

    @OneToMany(mappedBy = "producto", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProductoValorAtributo> atributos = new ArrayList<>();

    @OneToMany(mappedBy = "producto")
    private List<DetallePedido> detallesPedido;

    @OneToMany(mappedBy = "producto")
    private List<CarritoProducto> carritoProductos;

    @OneToMany(mappedBy = "producto", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProductoVariacion> variaciones = new ArrayList<>();

    public Producto() {}

    public Producto(int idProducto, String nombre, double precio, double precioRebaja, int stock,
                    String descripcionCorta, String descripcion, String imagenUrl, Categoria categoria) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.precio = precio;
        this.precioRebaja = precioRebaja;
        this.stock = stock;
        this.descripcionCorta = descripcionCorta;
        this.descripcion = descripcion;
        this.imagenUrl = imagenUrl;
        this.categoria = categoria;
    }

    public Producto(int idProducto) {
        this.idProducto = idProducto;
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

    public double getPrecioRebaja() { return precioRebaja; }
    public void setPrecioRebaja(double precioRebaja) { this.precioRebaja = precioRebaja; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public String getDescripcionCorta() { return descripcionCorta; }
    public void setDescripcionCorta(String descripcionCorta) { this.descripcionCorta = descripcionCorta; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }

    public List<ProductoValorAtributo> getAtributos() { return atributos; }
    public void setAtributos(List<ProductoValorAtributo> atributos) { this.atributos = atributos; }

    public List<DetallePedido> getDetallesPedido() { return detallesPedido; }
    public void setDetallesPedido(List<DetallePedido> detallesPedido) { this.detallesPedido = detallesPedido; }

    public List<CarritoProducto> getCarritoProductos() { return carritoProductos; }
    public void setCarritoProductos(List<CarritoProducto> carritoProductos) { this.carritoProductos = carritoProductos; }

    public List<ProductoVariacion> getVariaciones() { return variaciones; }
    public void setVariaciones(List<ProductoVariacion> variaciones) { this.variaciones = variaciones; }

    @Override
    public int hashCode() { return Integer.hashCode(idProducto); }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Producto)) return false;
        Producto other = (Producto) obj;
        return this.idProducto == other.idProducto;
    }
}
