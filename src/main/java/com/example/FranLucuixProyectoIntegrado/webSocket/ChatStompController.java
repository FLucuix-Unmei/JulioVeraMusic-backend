package com.example.FranLucuixProyectoIntegrado.webSocket;

import com.example.FranLucuixProyectoIntegrado.DTOs.ChatDTO;
import com.example.FranLucuixProyectoIntegrado.DTOs.MensajeDTO;
import com.example.FranLucuixProyectoIntegrado.entities.Chat;
import com.example.FranLucuixProyectoIntegrado.entities.Mensaje;
import com.example.FranLucuixProyectoIntegrado.entities.Usuario;
import com.example.FranLucuixProyectoIntegrado.services.ChatService;
import com.example.FranLucuixProyectoIntegrado.services.DTOConverter;
import com.example.FranLucuixProyectoIntegrado.services.MensajeService;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Controller
public class ChatStompController {

    private final MensajeService mensajeService;
    private final ChatService chatService;
    private final DTOConverter converter;
    private final SimpMessagingTemplate messagingTemplate;

    public ChatStompController(MensajeService mensajeService,
                               ChatService chatService,
                               DTOConverter converter,
                               SimpMessagingTemplate messagingTemplate) {
        this.mensajeService = mensajeService;
        this.chatService = chatService;
        this.converter = converter;
        this.messagingTemplate = messagingTemplate;
    }

    private Usuario asUsuario(Principal principal) {
        if (principal instanceof UsernamePasswordAuthenticationToken auth
                && auth.getPrincipal() instanceof Usuario u) {
            return u;
        }
        return null;
    }

    @MessageMapping("/chat/{idChat}/enviar")
    public void enviarMensaje(@DestinationVariable Long idChat,
                              @Payload MensajeDTO dto,
                              Principal principal) {

        Usuario usuario = asUsuario(principal);
        if (usuario == null) {
            return;
        }


        Chat chat = chatService.getChatPorId(idChat).orElse(null);
        if (chat == null || chat.isCerrado()) return;

        if (!"ADMIN".equals(usuario.getRol()) &&
                usuario.getIdUsuario() != chat.getCliente().getIdUsuario()) return;

        Mensaje mensaje = mensajeService.crearMensaje(dto.getContenido(), chat, usuario);
        MensajeDTO enviado = converter.mensajeToDTO(mensaje);

        messagingTemplate.convertAndSend("/topic/chat." + idChat, enviado);
    }

    @MessageMapping("/chat/{idChat}/leido")
    public void marcarLeido(@DestinationVariable Long idChat,
                            @Payload MensajeDTO dto,
                            Principal principal) {
        Usuario usuario = asUsuario(principal);
        if (usuario == null) return;

        Chat chat = chatService.getChatPorId(idChat).orElse(null);
        if (chat == null) return;

        if (!"ADMIN".equals(usuario.getRol()) &&
                usuario.getIdUsuario() != chat.getCliente().getIdUsuario()) return;

        Mensaje actualizado = mensajeService.marcarComoLeido(dto.getIdMensaje());
        MensajeDTO leido = converter.mensajeToDTO(actualizado);
        messagingTemplate.convertAndSend("/topic/chat." + idChat, leido);
    }

    @MessageMapping("/chat/{idChat}/cerrar")
    public void cerrarChat(@DestinationVariable Long idChat,
                           Principal principal) {
        Usuario usuario = asUsuario(principal);
        if (usuario == null || !"ADMIN".equals(usuario.getRol())) return;

        Chat chat = chatService.cerrarChat(idChat);
        ChatDTO cerrado = converter.chatToDTO(chat);
        messagingTemplate.convertAndSend("/topic/chat." + idChat, cerrado);
    }
}
