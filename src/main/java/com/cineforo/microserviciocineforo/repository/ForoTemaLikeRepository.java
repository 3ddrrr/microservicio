package com.cineforo.microserviciocineforo.repository;

import com.cineforo.microserviciocineforo.model.ForoTemaLike;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface ForoTemaLikeRepository extends JpaRepository<ForoTemaLike, UUID> {

    // Busca si existe un Like específico por Tema y Usuario (para verificar si ya existe)
    Optional<ForoTemaLike> findByTema_IdAndUsuario_Id(UUID temaId, UUID userId);

    // Método para eliminar un Like específico por Tema y Usuario
    void deleteByTema_IdAndUsuario_Id(UUID temaId, UUID userId);
}