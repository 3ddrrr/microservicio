package com.cineforo.microserviciocineforo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "likes_comentarios", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id", "comentario_id"}) // Restricción de unicidad
})
@Data
@NoArgsConstructor
public class LikeComentario {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    @Column(name = "created_at")
    private OffsetDateTime createdAt;

    // Relación con Usuario
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Usuario usuario;

    // Relación con Comentario
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "comentario_id", nullable = false)
    private Comentario comentario;

    @Column(name = "tipo", nullable = false)
    private String tipo; // Debe ser 'like' o 'dislike'
}