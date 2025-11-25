package com.example.FranLucuixProyectoIntegrado.controllers;

import com.example.FranLucuixProyectoIntegrado.DTOs.ChatDTO;
import com.example.FranLucuixProyectoIntegrado.entities.Chat;
import com.example.FranLucuixProyectoIntegrado.entities.Usuario;
import com.example.FranLucuixProyectoIntegrado.services.ChatService;
import com.example.FranLucuixProyectoIntegrado.services.DTOConverter;
import org.springframework.http.HttpStatus;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/chats")
public class ChatController {

    private final ChatService chatService;
    private final DTOConverter converter;
    private final SimpMessagingTemplate messagingTemplate;

    public ChatController(ChatService chatService,
                          DTOConverter converter,
                          SimpMessagingTemplate messagingTemplate) {
        this.chatService = chatService;
        this.converter = converter;
        this.messagingTemplate = messagingTemplate;
    }

    @PostMapping
    public ChatDTO crearChat(@RequestBody ChatDTO dto, Authentication auth) {
        Usuario usuario = (Usuario) auth.getPrincipal();

        if ("ADMIN".equals(usuario.getRol())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Solo los clientes pueden crear chats");
        }

        Chat chat = chatService.crearChat(dto.getTitulo(), usuario);
        ChatDTO chatDTO = converter.chatToDTO(chat);

        messagingTemplate.convertAndSend("/topic/chats", chatDTO);
        messagingTemplate.convertAndSend("/topic/chats/" + usuario.getIdUsuario(), chatDTO);

        return chatDTO;
    }



    @GetMapping("/mios")
    public List<ChatDTO> getMisChats(Authentication auth) {
        Usuario usuario = (Usuario) auth.getPrincipal();

        if ("ADMIN".equals(usuario.getRol())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Solo clientes pueden listar sus propios chats");
        }

        return chatService.getChatsPorCliente(usuario.getIdUsuario()).stream()
                .map(converter::chatToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping
    public List<ChatDTO> getTodosLosChats(Authentication auth) {
        Usuario usuario = (Usuario) auth.getPrincipal();

        if (!"ADMIN".equals(usuario.getRol())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No autorizado");
        }

        return chatService.getTodosLosChats().stream()
                .map(converter::chatToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{idChat}")
    public ChatDTO getChatPorId(@PathVariable Long idChat, Authentication auth) {
        Usuario usuario = (Usuario) auth.getPrincipal();
        Optional<Chat> chatOpt = chatService.getChatPorId(idChat);

        if (chatOpt.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Chat no encontrado");
        }

        Chat chat = chatOpt.get();

        if (!"ADMIN".equals(usuario.getRol()) &&
                usuario.getIdUsuario() != chat.getCliente().getIdUsuario()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No autorizado");
        }

        return converter.chatToDTO(chat);
    }

    @PutMapping("/{idChat}/cerrar")
    public ChatDTO cerrarChat(@PathVariable Long idChat, Authentication auth) {
        Usuario usuario = (Usuario) auth.getPrincipal();

        if (!"ADMIN".equals(usuario.getRol())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Solo admin puede cerrar chats");
        }

        Chat chat = chatService.cerrarChat(idChat);
        ChatDTO cerrado = converter.chatToDTO(chat);

        messagingTemplate.convertAndSend("/topic/chat." + idChat, cerrado);

        return cerrado;
    }
}
