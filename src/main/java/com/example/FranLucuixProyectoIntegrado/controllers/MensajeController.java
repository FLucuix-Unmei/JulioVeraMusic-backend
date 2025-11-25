package com.example.FranLucuixProyectoIntegrado.controllers;

import com.example.FranLucuixProyectoIntegrado.DTOs.MensajeDTO;
import com.example.FranLucuixProyectoIntegrado.entities.Chat;
import com.example.FranLucuixProyectoIntegrado.entities.Mensaje;
import com.example.FranLucuixProyectoIntegrado.entities.Usuario;
import com.example.FranLucuixProyectoIntegrado.services.ChatService;
import com.example.FranLucuixProyectoIntegrado.services.DTOConverter;
import com.example.FranLucuixProyectoIntegrado.services.MensajeService;
import org.springframework.http.HttpStatus;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/mensajes")
public class MensajeController {

    private final MensajeService mensajeService;
    private final ChatService chatService;
    private final DTOConverter converter;
    private final SimpMessagingTemplate messagingTemplate;

    public MensajeController(MensajeService mensajeService,
                             ChatService chatService,
                             DTOConverter converter,
                             SimpMessagingTemplate messagingTemplate) {
        this.mensajeService = mensajeService;
        this.chatService = chatService;
        this.converter = converter;
        this.messagingTemplate = messagingTemplate;
    }


    @PostMapping("/chat/{idChat}")
    public MensajeDTO enviarMensaje(@PathVariable Long idChat,
                                    @RequestBody MensajeDTO dto,
                                    Authentication auth) {
        Usuario usuario = (Usuario) auth.getPrincipal();
        Chat chat = chatService.getChatPorId(idChat)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Chat no encontrado"));

        if (!"ADMIN".equals(usuario.getRol()) &&
                usuario.getIdUsuario() != chat.getCliente().getIdUsuario()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No autorizado");
        }

        Mensaje mensaje = mensajeService.crearMensaje(dto.getContenido(), chat, usuario);
        MensajeDTO creado = converter.mensajeToDTO(mensaje);

        messagingTemplate.convertAndSend("/topic/chat." + idChat, creado);

        return creado;
    }

    @GetMapping("/chat/{idChat}")
    public List<MensajeDTO> getMensajesPorChat(@PathVariable Long idChat, Authentication auth) {
        Usuario usuario = (Usuario) auth.getPrincipal();
        Chat chat = chatService.getChatPorId(idChat)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Chat no encontrado"));

        if (!"ADMIN".equals(usuario.getRol()) &&
                usuario.getIdUsuario() != chat.getCliente().getIdUsuario()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No autorizado");
        }

        return mensajeService.getMensajesPorChat(chat).stream()
                .map(converter::mensajeToDTO)
                .collect(Collectors.toList());
    }

    @PutMapping("/{idMensaje}/leido")
    public MensajeDTO marcarComoLeido(@PathVariable Long idMensaje, Authentication auth) {
        Usuario usuario = (Usuario) auth.getPrincipal();

        Mensaje mensaje = mensajeService.getMensajePorId(idMensaje);
        Chat chat = mensaje.getChat();

        if (!"ADMIN".equals(usuario.getRol()) &&
                usuario.getIdUsuario() != chat.getCliente().getIdUsuario()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No autorizado");
        }

        Mensaje actualizado = mensajeService.marcarComoLeido(idMensaje);
        MensajeDTO leido = converter.mensajeToDTO(actualizado);

        messagingTemplate.convertAndSend("/topic/chat." + chat.getIdChat(), leido);

        return leido;
    }
}
