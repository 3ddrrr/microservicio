package com.cineforo.microserviciocineforo.repository;

import com.cineforo.microserviciocineforo.model.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface ComentarioRepository extends JpaRepository<Comentario, UUID> {

    // Comentarios asociados a una película (movie_id)
    List<Comentario> findByMovieId(Integer movieId);

    // Comentarios asociados a un tema de foro (tema_id)
    List<Comentario> findByTema_Id(UUID temaId);
}