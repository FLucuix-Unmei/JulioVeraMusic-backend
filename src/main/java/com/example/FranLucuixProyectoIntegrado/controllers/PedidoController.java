/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.FranLucuixProyectoIntegrado.controllers;

import com.example.FranLucuixProyectoIntegrado.DTOs.PedidoDTO;
import com.example.FranLucuixProyectoIntegrado.DTOs.ProductoDTO;
import com.example.FranLucuixProyectoIntegrado.DTOs.UsuarioDTO;
import com.example.FranLucuixProyectoIntegrado.entities.Pedido;
import com.example.FranLucuixProyectoIntegrado.entities.Usuario;
import com.example.FranLucuixProyectoIntegrado.services.EmailService;
import com.example.FranLucuixProyectoIntegrado.services.PedidoService;
import com.example.FranLucuixProyectoIntegrado.services.UsuarioService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author francis
 */
@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;
    
    @Autowired
    private UsuarioService usuarioService;
    
      @Autowired
    private EmailService emailService;

    @GetMapping
    public List<PedidoDTO> getAllPedidos() {
        return pedidoService.findAll();
    }

    @PostMapping
    public ResponseEntity<?> createPedido(@RequestBody @Valid PedidoDTO dto) {
        try {
            PedidoDTO pedido = pedidoService.createPedido(dto);
            UsuarioDTO user = usuarioService.findById(pedido.getIdUsuario());
            String htmlPedido =
                    "<h2>¡Gracias por tu compra, " + user.getNombre() + "!</h2>"
                            + "<p>Hemos recibido tu pedido <strong>#" + pedido.getIdPedido() + "</strong>.</p>"
                            + "<p>Estamos preparando tus productos y te avisaremos cuando sea enviado.</p>"
                            + "<hr>"
                            + "<p><strong>Resumen del pedido:</strong></p>"
                            + "<ul>"
                            + "  <li><strong>Número de pedido:</strong> " + pedido.getIdPedido() + "</li>"
                            + "  <li><strong>Estado:</strong> En preparación</li>"
                            + "</ul>"
                            + "<p>🎶 Gracias por confiar en <strong>La Tienda de Música</strong>.</p>"
                            + "<p><a href=\"https://midominio.com/cuenta/pedidos\" "
                            + "style=\"background-color:#007bff;color:#fff;padding:10px 12px;text-decoration:none;border-radius:6px;display:inline-block;\">"
                            + "Ver mis pedidos</a></p>";

            emailService.enviarCorreo(
                    user.getEmail(),
                    "🛍️ Confirmación de tu pedido #" + pedido.getIdPedido(),
                    htmlPedido
            );



            return new ResponseEntity<>(pedido, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al crear el pedido");
        }
    }


    @PutMapping("/{id}")
    public ResponseEntity<PedidoDTO> updatePedido(@PathVariable int id, @RequestBody @Valid PedidoDTO dto) {
        PedidoDTO updated = pedidoService.updatePedido(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePedido(@PathVariable int id) {
        pedidoService.deletePedido(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoDTO> getPedido(@PathVariable int id) {
        PedidoDTO pedido = pedidoService.findById(id);
        return ResponseEntity.ok(pedido);
    }

    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<List<PedidoDTO>> getPedidosPorUsuario(@PathVariable int idUsuario) {
        List<PedidoDTO> pedidos = pedidoService.findByUsuarioId(idUsuario);
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/validar-stock/{idCarrito}")
    public ResponseEntity<List<ProductoDTO>> validarStock(@PathVariable int idCarrito) {
        try {
            List<ProductoDTO> sinStock = pedidoService.validarStockCarrito(idCarrito);
            return ResponseEntity.ok(sinStock);
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(null);
        }
    }


}

