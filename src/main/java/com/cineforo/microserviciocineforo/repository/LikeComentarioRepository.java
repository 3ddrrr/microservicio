package com.cineforo.microserviciocineforo.repository;

import com.cineforo.microserviciocineforo.model.LikeComentario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface LikeComentarioRepository extends JpaRepository<LikeComentario, UUID> {

    // Busca si existe un Like/Dislike específico por Comentario y Usuario
    Optional<LikeComentario> findByComentario_IdAndUsuario_Id(UUID comentarioId, UUID userId);

    // Elimina un Like/Dislike específico (necesario para cambiar el estado de like a dislike o viceversa)
    void deleteByComentario_IdAndUsuario_Id(UUID comentarioId, UUID userId);
}