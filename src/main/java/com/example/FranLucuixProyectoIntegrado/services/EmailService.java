package com.example.FranLucuixProyectoIntegrado.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Map;

@Service
public class EmailService {

    @Value("${brevo.api.key}")
    private String apiKey;

    @Value("${brevo.sender.email}")
    private String senderEmail;

    @Value("${brevo.sender.name}")
    private String senderName;

    private static final String API_URL = "https://api.brevo.com/v3/smtp/email";

    public void enviarCorreo(String para, String asunto, String cuerpoHtml) {
        try {
            RestTemplate restTemplate = new RestTemplate();

            Map<String, Object> requestBody = Map.of(
                    "sender", Map.of(
                            "email", senderEmail,
                            "name", senderName
                    ),
                    "to", List.of(
                            Map.of("email", para)
                    ),
                    "subject", asunto,
                    "htmlContent", "<html><body>" + cuerpoHtml + "</body></html>"
            );

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("api-key", apiKey);

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(API_URL, entity, String.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                System.out.println(" Email enviado correctamente a " + para);
            } else {
                System.err.println("Error: " + response.getStatusCode() + " - " + response.getBody());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
