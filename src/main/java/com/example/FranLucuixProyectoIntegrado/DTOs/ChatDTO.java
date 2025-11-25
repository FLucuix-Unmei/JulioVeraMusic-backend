package com.example.FranLucuixProyectoIntegrado.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public class ChatDTO {

    private Long idChat;

    @NotBlank(message = "El título es obligatorio")
    @Size(min = 5, max = 50, message = "El título debe tener entre 5 y 50 caracteres")
    private String titulo;

    private int idCliente;
    private LocalDateTime fechaCreacion;
    private boolean cerrado;
    private LocalDateTime fechaCierre;

    public ChatDTO() {}

    public ChatDTO(Long idChat, String titulo, int idCliente,
                   LocalDateTime fechaCreacion, boolean cerrado, LocalDateTime fechaCierre) {
        this.idChat = idChat;
        this.titulo = titulo;
        this.idCliente = idCliente;
        this.fechaCreacion = fechaCreacion;
        this.cerrado = cerrado;
        this.fechaCierre = fechaCierre;
    }

    public Long getIdChat() { return idChat; }
    public void setIdChat(Long idChat) { this.idChat = idChat; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
    public boolean isCerrado() { return cerrado; }
    public void setCerrado(boolean cerrado) { this.cerrado = cerrado; }
    public LocalDateTime getFechaCierre() { return fechaCierre; }
    public void setFechaCierre(LocalDateTime fechaCierre) { this.fechaCierre = fechaCierre; }
}
