package com.cineforo.microserviciocineforo.service;

import com.cineforo.microserviciocineforo.model.ForoTema;
import com.cineforo.microserviciocineforo.model.ForoTemaLike;
import com.cineforo.microserviciocineforo.model.Usuario;
import com.cineforo.microserviciocineforo.repository.ForoTemaLikeRepository;
import com.cineforo.microserviciocineforo.repository.ForoTemaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ForoTemaService {

    @Autowired
    private ForoTemaRepository temaRepository;

    @Autowired
    private ForoTemaLikeRepository temaLikeRepository;

    public List<ForoTema> listarTodos() {
        return temaRepository.findAll();
    }

    public Optional<ForoTema> obtenerPorId(UUID id) {
        return temaRepository.findById(id);
    }

    @Transactional
    public ForoTema crearTema(ForoTema nuevoTema) {
        if (nuevoTema.getCreatedAt() == null) {
            nuevoTema.setCreatedAt(OffsetDateTime.now());
        }
        if (nuevoTema.getLikes() == null) {
            nuevoTema.setLikes(0);
        }
        if (nuevoTema.getNumComentarios() == null) {
            nuevoTema.setNumComentarios(0);
        }
        return temaRepository.save(nuevoTema);
    }

    // LÓGICA DE LIKES

    @Transactional
    public ForoTema darLike(UUID temaId, UUID userId) {
        // 1. Verificar si el like ya existe
        Optional<ForoTemaLike> existingLike = temaLikeRepository.findByTema_IdAndUsuario_Id(temaId, userId);

        if (existingLike.isPresent()) {
            throw new RuntimeException("El usuario ya le dio like a este tema.");
        }

        // 2. Crear y guardar el registro del Like
        ForoTema tema = temaRepository.findById(temaId)
                .orElseThrow(() -> new RuntimeException("Tema no encontrado."));

        ForoTemaLike newLike = new ForoTemaLike();
        newLike.setTema(tema);
        newLike.setUsuario(new Usuario()); // Solo necesitamos el ID del usuario
        newLike.getUsuario().setId(userId);
        newLike.setCreatedAt(OffsetDateTime.now());

        temaLikeRepository.save(newLike);

        // 3. Actualizar el contador de likes en el Tema
        tema.setLikes(tema.getLikes() + 1);
        return temaRepository.save(tema);
    }

    @Transactional
    public ForoTema quitarLike(UUID temaId, UUID userId) {
        // 1. Eliminar el registro del Like de la tabla foro_tema_likes
        temaLikeRepository.deleteByTema_IdAndUsuario_Id(temaId, userId);

        // 2. Actualizar el contador de likes en el Tema
        ForoTema tema = temaRepository.findById(temaId)
                .orElseThrow(() -> new RuntimeException("Tema no encontrado."));

        // Asegurar que el contador no baje de cero
        if (tema.getLikes() > 0) {
            tema.setLikes(tema.getLikes() - 1);
        }
        return temaRepository.save(tema);
    }
}