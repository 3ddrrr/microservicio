package com.cineforo.microserviciocineforo.service;

import com.cineforo.microserviciocineforo.model.Comentario;
import com.cineforo.microserviciocineforo.model.LikeComentario;
import com.cineforo.microserviciocineforo.model.Usuario;


import com.cineforo.microserviciocineforo.repository.ComentarioRepository;
import com.cineforo.microserviciocineforo.repository.ForoTemaRepository;
import com.cineforo.microserviciocineforo.repository.LikeComentarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ComentarioService {

    @Autowired
    private ComentarioRepository comentarioRepository;

    @Autowired
    private LikeComentarioRepository likeComentarioRepository;

    @Autowired
    private ForoTemaRepository temaRepository;

    // OPERACIONES DE COMENTARIOS

    public List<Comentario> obtenerComentariosPorPelicula(Integer movieId) {
        return comentarioRepository.findByMovieId(movieId);
    }

    public List<Comentario> obtenerComentariosPorTema(UUID temaId) {
        return comentarioRepository.findByTema_Id(temaId);
    }

    @Transactional
    public Comentario crearComentario(Comentario nuevoComentario) {
        if (nuevoComentario.getCreatedAt() == null) {
            nuevoComentario.setCreatedAt(OffsetDateTime.now());
        }
        if (nuevoComentario.getLikes() == null) {
            nuevoComentario.setLikes(0);
        }
        if (nuevoComentario.getDislikes() == null) {
            nuevoComentario.setDislikes(0);
        }

        // Lógica de negocio: Si es un comentario de foro, actualiza el contador de comentarios del tema
        if (nuevoComentario.getTema() != null && nuevoComentario.getTema().getId() != null) {
            UUID temaId = nuevoComentario.getTema().getId();
            temaRepository.findById(temaId).ifPresent(tema -> {
                tema.setNumComentarios(tema.getNumComentarios() + 1);
                temaRepository.save(tema);
            });
        }

        return comentarioRepository.save(nuevoComentario);
    }

    // OPERACIONES DE LIKES/DISLIKES

    @Transactional
    public Comentario gestionarLikeDislike(UUID comentarioId, UUID userId, String tipo) {
        Comentario comentario = comentarioRepository.findById(comentarioId)
                .orElseThrow(() -> new RuntimeException("Comentario no encontrado."));

        Optional<LikeComentario> existingVote = likeComentarioRepository.findByComentario_IdAndUsuario_Id(comentarioId, userId);

        // El usuario ya votó
        if (existingVote.isPresent()) {
            LikeComentario votoExistente = existingVote.get();
            String tipoExistente = votoExistente.getTipo();

            // Caso 1: Quitar el voto
            if (tipoExistente.equals(tipo)) {
                likeComentarioRepository.delete(votoExistente);
                comentario.setLikes(tipo.equals("like") ? comentario.getLikes() - 1 : comentario.getLikes());
                comentario.setDislikes(tipo.equals("dislike") ? comentario.getDislikes() - 1 : comentario.getDislikes());
            }
            // Caso 2: Cambiar el voto (de like a dislike o viceversa)
            else {
                // Actualiza el contador anterior (resta)
                comentario.setLikes(tipoExistente.equals("like") ? comentario.getLikes() - 1 : comentario.getLikes());
                comentario.setDislikes(tipoExistente.equals("dislike") ? comentario.getDislikes() - 1 : comentario.getDislikes());

                // Actualiza el contador nuevo (suma)
                comentario.setLikes(tipo.equals("like") ? comentario.getLikes() + 1 : comentario.getLikes());
                comentario.setDislikes(tipo.equals("dislike") ? comentario.getDislikes() + 1 : comentario.getDislikes());

                // Actualiza el registro del voto
                votoExistente.setTipo(tipo);
                votoExistente.setCreatedAt(OffsetDateTime.now());
                likeComentarioRepository.save(votoExistente);
            }
        }
        // El usuario vota por primera vez
        else {
            LikeComentario nuevoVoto = new LikeComentario();
            nuevoVoto.setComentario(comentario);
            nuevoVoto.setUsuario(new Usuario()); // Solo necesitamos el ID
            nuevoVoto.getUsuario().setId(userId);
            nuevoVoto.setTipo(tipo);
            nuevoVoto.setCreatedAt(OffsetDateTime.now());

            likeComentarioRepository.save(nuevoVoto);

            // Actualiza el contador
            comentario.setLikes(tipo.equals("like") ? comentario.getLikes() + 1 : comentario.getLikes());
            comentario.setDislikes(tipo.equals("dislike") ? comentario.getDislikes() + 1 : comentario.getDislikes());
        }

        return comentarioRepository.save(comentario);
    }
}