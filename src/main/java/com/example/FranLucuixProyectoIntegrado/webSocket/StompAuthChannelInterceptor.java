package com.example.FranLucuixProyectoIntegrado.webSocket;

import com.example.FranLucuixProyectoIntegrado.entities.Usuario;
import com.example.FranLucuixProyectoIntegrado.repositories.IUsuarioRepository;
import com.example.FranLucuixProyectoIntegrado.services.JwtService;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class StompAuthChannelInterceptor implements ChannelInterceptor {

    private final JwtService jwtService;
    private final IUsuarioRepository usuarioRepository;

    private final Map<String, UsernamePasswordAuthenticationToken> sessions = new ConcurrentHashMap<>();

    public StompAuthChannelInterceptor(JwtService jwtService, IUsuarioRepository usuarioRepository) {
        this.jwtService = jwtService;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public Message<?> preSend(Message<?> message, MessageChannel channel) {
        StompHeaderAccessor acc = StompHeaderAccessor.wrap(message);
        StompCommand cmd = acc.getCommand();
        String sessionId = acc.getSessionId();

        if (cmd == null) return message;

        switch (cmd) {
            case CONNECT: {
                String authHeader = acc.getFirstNativeHeader("Authorization");
                if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                    throw new IllegalArgumentException("Falta header Authorization");
                }
                String token = authHeader.substring(7);
                String username = jwtService.extractUsername(token);

                Usuario usuario = usuarioRepository.findByNombreOrEmail(username, username)
                        .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

                if (!jwtService.isTokenValid(token, usuario)) {
                    throw new IllegalArgumentException("Token inválido");
                }

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(usuario, null, usuario.getAuthorities());

                sessions.put(sessionId, authentication);

                acc.setUser(authentication);
                return MessageBuilder.createMessage(message.getPayload(), acc.getMessageHeaders());
            }

            case SEND:
            case SUBSCRIBE: {
                if (acc.getUser() == null && sessionId != null) {
                    UsernamePasswordAuthenticationToken auth = sessions.get(sessionId);
                    if (auth != null) {
                        acc.setUser(auth);
                        return MessageBuilder.createMessage(message.getPayload(), acc.getMessageHeaders());
                    }
                }
                return message;
            }

            case DISCONNECT: {
                if (sessionId != null) {
                    sessions.remove(sessionId);
                }
                return message;
            }

            default:
                return message;
        }
    }
}
