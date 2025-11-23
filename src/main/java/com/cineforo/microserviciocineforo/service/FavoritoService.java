package com.cineforo.microserviciocineforo.service;

import com.cineforo.microserviciocineforo.model.Favorito;
import com.cineforo.microserviciocineforo.repository.FavoritoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class FavoritoService {

    @Autowired
    private FavoritoRepository favoritoRepository;

    public List<Favorito> obtenerFavoritosPorUsuario(UUID userId) {
        // Usa el método personalizado del repositorio
        return favoritoRepository.findByUsuario_Id(userId);
    }

    public Optional<Favorito> obtenerFavoritoPorId(UUID id) {
        return favoritoRepository.findById(id);
    }

    @Transactional
    public Favorito agregarFavorito(Favorito nuevoFavorito) {
        // 1. Verificar si ya existe el favorito (lógica de negocio)
        List<Favorito> existentes = favoritoRepository.findByUsuario_Id(nuevoFavorito.getUsuario().getId());

        boolean yaExiste = existentes.stream()
                .anyMatch(f -> f.getMovieId().equals(nuevoFavorito.getMovieId()));

        if (yaExiste) {
            throw new RuntimeException("Esta película ya está en la lista de favoritos del usuario.");
        }

        // 2. Establecer el created_at y guardar
        if (nuevoFavorito.getCreatedAt() == null) {
            nuevoFavorito.setCreatedAt(OffsetDateTime.now());
        }
        return favoritoRepository.save(nuevoFavorito);
    }

    public void eliminarFavorito(UUID id) {
        favoritoRepository.deleteById(id);
    }
}