package com.example.FranLucuixProyectoIntegrado.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import sis.redsys.api.ApiMacSha256;

import java.util.HashMap;
import java.util.Map;

@Service
public class RedsysService {

    @Value("${redsys.fuc}")
    private String merchantFuc;

    @Value("${redsys.terminal}")
    private String merchantTerminal;

    @Value("${redsys.moneda:978}")
    private String merchantCurrency;

    @Value("${redsys.clave.sha256}")
    private String secretKey;

    @Value("${redsys.url.notificacion}")
    private String notificationUrl;

    @Value("${frontend.url}")
    private String frontendUrl;

    @Value("${redsys.url.tpv:https://sis-t.redsys.es:25443/sis/realizarPago}")
    private String redsysUrl;

    public Map<String, String> crearPago(String idPedido, double total, String nombreComercio) {
        try {
            ApiMacSha256 apiMacSha256 = new ApiMacSha256();

            String amount = String.valueOf((int) Math.round(total * 100));
            String order = generarCodigoPedido(idPedido);

            apiMacSha256.setParameter("DS_MERCHANT_AMOUNT", amount);
            apiMacSha256.setParameter("DS_MERCHANT_ORDER", order);
            apiMacSha256.setParameter("DS_MERCHANT_MERCHANTCODE", merchantFuc);
            apiMacSha256.setParameter("DS_MERCHANT_CURRENCY", merchantCurrency);
            apiMacSha256.setParameter("DS_MERCHANT_TRANSACTIONTYPE", "0");
            apiMacSha256.setParameter("DS_MERCHANT_TERMINAL", merchantTerminal);
            apiMacSha256.setParameter("DS_MERCHANT_MERCHANTURL", notificationUrl);
            apiMacSha256.setParameter("DS_MERCHANT_URLOK", frontendUrl + "/pago-ok");
            apiMacSha256.setParameter("DS_MERCHANT_URLKO", frontendUrl + "/pago-error");
            apiMacSha256.setParameter("DS_MERCHANT_MERCHANTNAME", nombreComercio);

            String merchantParameters = apiMacSha256.createMerchantParameters();
            String signature = apiMacSha256.createMerchantSignature(secretKey);

            Map<String, String> respuesta = new HashMap<>();
            respuesta.put("Ds_SignatureVersion", "HMAC_SHA256_V1");
            respuesta.put("Ds_MerchantParameters", merchantParameters);
            respuesta.put("Ds_Signature", signature);
            respuesta.put("urlTPV", redsysUrl);

            return respuesta;
        } catch (Exception e) {
            throw new RuntimeException("Error al generar los parámetros de Redsys: " + e.getMessage(), e);
        }
    }

    private String generarCodigoPedido(String idPedido) {
        String base = String.format("%012d", Integer.parseInt(idPedido));
        return base.substring(base.length() - 12);
    }

    public boolean validarNotificacion(String params, String signatureRecibida) {
        try {
            ApiMacSha256 apiMacSha256 = new ApiMacSha256();
            String signatureCalculada = apiMacSha256.createMerchantSignatureNotif(secretKey, params);
            return signatureCalculada.equals(signatureRecibida);
        } catch (Exception e) {
            return false;
        }
    }
}
