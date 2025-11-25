package com.example.FranLucuixProyectoIntegrado.repositories;

import com.example.FranLucuixProyectoIntegrado.entities.Chat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IChatRepository extends JpaRepository<Chat, Long> {

    List<Chat> findByClienteIdUsuario(int idCliente);

    List<Chat> findByCerradoFalse();
}
