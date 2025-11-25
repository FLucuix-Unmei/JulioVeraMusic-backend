/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.FranLucuixProyectoIntegrado.services;

import com.example.FranLucuixProyectoIntegrado.DTOs.DetallePedidoDTO;
import com.example.FranLucuixProyectoIntegrado.DTOs.PedidoDTO;
import com.example.FranLucuixProyectoIntegrado.DTOs.ProductoDTO;
import com.example.FranLucuixProyectoIntegrado.entities.*;
import com.example.FranLucuixProyectoIntegrado.repositories.ICarritoProductoRepository;
import com.example.FranLucuixProyectoIntegrado.repositories.IPedidoRepository;
import com.example.FranLucuixProyectoIntegrado.repositories.IProductoRepository;
import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class PedidoService {

    @Autowired
    private IPedidoRepository pedidoRepository;

    @Autowired
    private IProductoRepository productoRepository;

    @Autowired
    private ICarritoProductoRepository carritoProductoRepository;

    @Autowired
    private DTOConverter dtoConverter;

    public List<PedidoDTO> findAll() {
        List<Pedido> pedidos = pedidoRepository.findAll();
        List<PedidoDTO> pedidosDTO = new ArrayList<>();

        for (Pedido p : pedidos) {
            pedidosDTO.add(dtoConverter.pedidoToDTO(p));
        }

        return pedidosDTO;
    }

    public PedidoDTO findById(int id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
        return dtoConverter.pedidoToDTO(pedido);
    }

    @Transactional
    public PedidoDTO createPedido(PedidoDTO dto) {
        Pedido pedido = dtoConverter.pedidoToEntity(dto);

        Pedido pedidoGuardado = pedidoRepository.save(pedido);

        if (dto.getDetalles() != null && !dto.getDetalles().isEmpty()) {
            List<DetallePedido> detalles = new ArrayList<>();

            for (DetallePedidoDTO d : dto.getDetalles()) {
                Producto producto = productoRepository.findById(d.getIdProducto())
                        .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + d.getIdProducto()));

                if (producto.getStock() < d.getCantidad()) {
                    throw new IllegalArgumentException(
                            "Producto " + producto.getNombre() +
                                    " sin stock suficiente. Disponible: " +
                                    producto.getStock() + ", solicitado: " + d.getCantidad()
                    );
                }

                producto.setStock(producto.getStock() - d.getCantidad());
                productoRepository.save(producto);

                DetallePedido detalle = dtoConverter.detallePedidoToEntity(d, producto, pedidoGuardado);
                detalles.add(detalle);
            }

            pedidoGuardado.setDetalles(detalles);
            pedidoGuardado = pedidoRepository.save(pedidoGuardado);
        }

        return dtoConverter.pedidoToDTO(pedidoGuardado);
    }




    @Transactional
    public PedidoDTO updatePedido(int id, PedidoDTO dto) {
        Pedido existing = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));

        existing.setFechapedido(dto.getFechaPedido());
        existing.setTotal(dto.getTotal());
        existing.setEstado(dto.getEstado());
        existing.setDireccion(dto.getDireccion());
        existing.setFechaEntrega(dto.getFechaEntrega());

        existing.setUsuario(new Usuario(dto.getIdUsuario()));
        existing.setMetodoPago(new MetodoPago(dto.getIdPago()));

        return dtoConverter.pedidoToDTO(pedidoRepository.save(existing));
    }

    public List<PedidoDTO> findByUsuarioId(int idUsuario) {
        List<Pedido> pedidos = pedidoRepository.findByUsuarioIdUsuario(idUsuario);

        return pedidos.stream()
                .map(dtoConverter::pedidoToDTO)
                .toList();
    }

    public List<ProductoDTO> validarStockCarrito(int idCarrito) {
        List<CarritoProducto> productosCarrito = carritoProductoRepository.findByCarritoIdCarrito(idCarrito);

        List<ProductoDTO> sinStock = new ArrayList<>();

        for (CarritoProducto cp : productosCarrito) {
            Producto producto = cp.getProducto();
            if (cp.getCantidad() > producto.getStock()) {
                sinStock.add(dtoConverter.productoToDTO(producto));
            }
        }

        return sinStock;
    }


    @Transactional
    public void deletePedido(int id) {
        if (!pedidoRepository.existsById(id)) {
            throw new RuntimeException("Pedido no encontrado");
        }
        pedidoRepository.deleteById(id);
    }

    public void marcarComoPagado(String idPedido) {
        Pedido pedido = pedidoRepository.findById(Integer.parseInt(idPedido))
                .orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado"));
        pedido.setEstado("PAGADO");
        pedido.setFechaEntrega(LocalDate.now());
        pedidoRepository.save(pedido);
    }

    public void marcarComoFallido(String idPedido) {
        Pedido pedido = pedidoRepository.findById(Integer.parseInt(idPedido))
                .orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado"));
        pedido.setEstado("FALLIDO");
        pedidoRepository.save(pedido);
    }
}
