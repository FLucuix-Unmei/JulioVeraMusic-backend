package com.example.FranLucuixProyectoIntegrado.services;

import com.example.FranLucuixProyectoIntegrado.entities.Chat;
import com.example.FranLucuixProyectoIntegrado.entities.Mensaje;
import com.example.FranLucuixProyectoIntegrado.entities.Usuario;
import com.example.FranLucuixProyectoIntegrado.repositories.IMensajeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MensajeService {

    private final IMensajeRepository mensajeRepository;

    public MensajeService(IMensajeRepository mensajeRepository) {
        this.mensajeRepository = mensajeRepository;
    }

    @Transactional
    public Mensaje crearMensaje(String contenido, Chat chat, Usuario usuario) {
        if (chat.isCerrado()) {
            throw new IllegalStateException("No se pueden enviar mensajes en un chat cerrado");
        }
        Mensaje mensaje = new Mensaje(contenido, chat, usuario);
        return mensajeRepository.save(mensaje);
    }

    @Transactional(readOnly = true)
    public Mensaje getMensajePorId(long id) {
        return mensajeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mensaje no encontrado"));
    }


    @Transactional(readOnly = true)
    public List<Mensaje> getMensajesPorChat(Chat chat) {
        return mensajeRepository.findByChatIdChatOrderByFechaEnvioAsc(chat.getIdChat());
    }

    @Transactional
    public Mensaje marcarComoLeido(long idMensaje) {
        Mensaje mensaje = mensajeRepository.findById(idMensaje)
                .orElseThrow(() -> new RuntimeException("Mensaje no encontrado"));
        mensaje.setLeido(true);
        return mensajeRepository.save(mensaje);
    }
}
