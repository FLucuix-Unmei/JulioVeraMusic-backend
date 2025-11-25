/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.FranLucuixProyectoIntegrado.controllers;

import com.example.FranLucuixProyectoIntegrado.DTOs.MetodoPagoDTO;
import com.example.FranLucuixProyectoIntegrado.DTOs.PedidoDTO;
import com.example.FranLucuixProyectoIntegrado.entities.MetodoPago;
import com.example.FranLucuixProyectoIntegrado.services.MetodoPagoService;
import com.example.FranLucuixProyectoIntegrado.services.PedidoService;
import com.example.FranLucuixProyectoIntegrado.services.RedsysService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sis.redsys.api.ApiMacSha256;

/**
 *
 * @author francis
 */
@RestController
@RequestMapping("/api/pagos")
public class MetodoPagoController {

    @Autowired
    private MetodoPagoService metodoPagoService;

    @Autowired
    private RedsysService redsysService;

    @Autowired
    private PedidoService pedidoService;

    @GetMapping
    public List<MetodoPagoDTO> getAllMetodosPago() {
        return metodoPagoService.findAll();
    }
    
     @PostMapping
    public ResponseEntity<MetodoPagoDTO> createMetodoPago(@RequestBody @Valid MetodoPagoDTO dto) {
        MetodoPagoDTO created = metodoPagoService.createMetodoPago(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MetodoPagoDTO> updateMetodoPago(@PathVariable int id, @RequestBody @Valid MetodoPagoDTO dto) {
        MetodoPagoDTO updated = metodoPagoService.updateMetodoPago(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMetodoPago(@PathVariable int id) {
        metodoPagoService.deleteMetodoPago(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MetodoPagoDTO> getMetodoPago(@PathVariable int id) {
        MetodoPagoDTO metodo = metodoPagoService.findById(id);
        return ResponseEntity.ok(metodo);
    }

    @PostMapping("/redsys/crear")
    public ResponseEntity<?> crearPagoRedsys(@RequestParam int idPedido) {
        try {
            PedidoDTO pedido = pedidoService.findById(idPedido);
            if (pedido == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Pedido no encontrado");
            }

            Map<String, String> datosPago = redsysService.crearPago(
                    String.valueOf(pedido.getIdPedido()),
                    pedido.getTotal(),
                    "Julio Vera Tienda"
            );

            return ResponseEntity.ok(datosPago);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al generar el pago: " + e.getMessage());
        }
    }

    @PostMapping("/redsys/notificacion")
    public ResponseEntity<String> notificacionPago(
            @RequestParam("Ds_SignatureVersion") String version,
            @RequestParam("Ds_MerchantParameters") String merchantParams,
            @RequestParam("Ds_Signature") String signature
    ) {
        try {
            boolean valido = redsysService.validarNotificacion(merchantParams, signature);

            if (!valido) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Firma inválida");
            }

            ApiMacSha256 apiMacSha256 = new ApiMacSha256();
            String decoded = apiMacSha256.decodeMerchantParameters(merchantParams);
            JSONObject datos = new JSONObject(decoded);

            String order = datos.getString("Ds_Order");
            String responseCode = datos.getString("Ds_Response");

            if (Integer.parseInt(responseCode) < 100) {
                pedidoService.marcarComoPagado(order);
                return ResponseEntity.ok("Pago correcto");
            } else {
                pedidoService.marcarComoFallido(order);
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Pago rechazado");
            }

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error procesando la notificación: " + e.getMessage());
        }
    }
}

