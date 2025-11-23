package com.cineforo.microserviciocineforo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "foro_tema_likes", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"tema_id", "user_id"})
})
@Data
@NoArgsConstructor
public class ForoTemaLike {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    @Column(name = "created_at")
    private OffsetDateTime createdAt;

    // Clave Foránea a la tabla foro_temas
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tema_id", nullable = false)
    private ForoTema tema;

    // Clave Foránea a la tabla usuarios
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Usuario usuario;
}