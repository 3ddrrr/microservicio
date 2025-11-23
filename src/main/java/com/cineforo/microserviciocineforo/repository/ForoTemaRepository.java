package com.cineforo.microserviciocineforo.repository;

import com.cineforo.microserviciocineforo.model.ForoTema;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface ForoTemaRepository extends JpaRepository<ForoTema, UUID> {
}