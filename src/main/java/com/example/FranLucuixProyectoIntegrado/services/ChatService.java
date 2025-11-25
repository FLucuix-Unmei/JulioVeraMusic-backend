package com.example.FranLucuixProyectoIntegrado.services;

import com.example.FranLucuixProyectoIntegrado.entities.Chat;
import com.example.FranLucuixProyectoIntegrado.entities.Usuario;
import com.example.FranLucuixProyectoIntegrado.repositories.IChatRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ChatService {

    private final IChatRepository chatRepository;

    public ChatService(IChatRepository chatRepository) {
        this.chatRepository = chatRepository;
    }

    public Chat crearChat(String titulo, Usuario cliente) {
        Chat chat = new Chat(titulo, cliente);
        return chatRepository.save(chat);
    }

    public Optional<Chat> getChatPorId(Long id) {
        return chatRepository.findById(id);
    }

    public List<Chat> getTodosLosChats() {
        return chatRepository.findAll();
    }

    public List<Chat> getChatsPorCliente(int idCliente) {
        return chatRepository.findByClienteIdUsuario(idCliente);
    }

    public List<Chat> getChatsAbiertos() {
        return chatRepository.findByCerradoFalse();
    }

    public Chat cerrarChat(Long chatId) {
        Chat chat = chatRepository.findById(chatId)
                .orElseThrow(() -> new IllegalStateException("Chat no encontrado"));
        chat.setCerrado(true); // esto ya pone fechaCierre en la entidad
        return chatRepository.save(chat);
    }

}
