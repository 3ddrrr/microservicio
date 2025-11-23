package com.cineforo.microserviciocineforo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "favoritos", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id", "movie_id"}) // UNIQUE(user_id, movie_id)
})
@Data
@NoArgsConstructor
public class Favorito { // Clase en Java

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id; // Declaración de variable Java

    @Column(name = "created_at")
    private OffsetDateTime createdAt;

    // Clave Foránea a la tabla usuarios
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Usuario usuario;

    @Column(name = "movie_id", nullable = false)
    private Integer movieId;

    @Column(name = "movie_title")
    private String movieTitle;

    @Column(name = "movie_poster")
    private String moviePoster;

    @Column(name = "movie_rating")
    private BigDecimal movieRating;
}
