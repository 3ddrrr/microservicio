package com.cineforo.microserviciocineforo.repository;

import com.cineforo.microserviciocineforo.model.Favorito;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface FavoritoRepository extends JpaRepository<Favorito, UUID> {

    // Busca todos los Favoritos que pertenecen a un Usuario específico
    List<Favorito> findByUsuario_Id(UUID userId);
}