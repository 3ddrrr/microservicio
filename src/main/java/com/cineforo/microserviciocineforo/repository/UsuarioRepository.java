package com.cineforo.microserviciocineforo.repository;

import com.cineforo.microserviciocineforo.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

// JpaRepository<[Modelo], [Tipo de ID]>
public interface UsuarioRepository extends JpaRepository<Usuario, UUID> {
}