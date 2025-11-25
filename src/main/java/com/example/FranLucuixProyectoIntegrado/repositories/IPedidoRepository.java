
package com.example.FranLucuixProyectoIntegrado.repositories;

import com.example.FranLucuixProyectoIntegrado.entities.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface IPedidoRepository extends JpaRepository<Pedido, Integer>{
    List<Pedido> findByUsuarioIdUsuario(int idUsuario);

}
