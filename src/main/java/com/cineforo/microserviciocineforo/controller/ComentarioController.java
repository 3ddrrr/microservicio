package com.cineforo.microserviciocineforo.controller;

import com.cineforo.microserviciocineforo.model.Comentario;
import com.cineforo.microserviciocineforo.service.ComentarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/comentarios")
public class ComentarioController {

    @Autowired
    private ComentarioService comentarioService;

    // GET /api/comentarios/pelicula/{movieId}: Comentarios de película
    @GetMapping("/pelicula/{movieId}")
    public List<Comentario> obtenerComentariosPorPelicula(@PathVariable Integer movieId) {
        return comentarioService.obtenerComentariosPorPelicula(movieId);
    }

    // GET /api/comentarios/tema/{temaId}: Comentarios de tema de foro
    @GetMapping("/tema/{temaId}")
    public List<Comentario> obtenerComentariosPorTema(@PathVariable UUID temaId) {
        return comentarioService.obtenerComentariosPorTema(temaId);
    }

    // POST /api/comentarios: Crear nuevo comentario
    @PostMapping
    public ResponseEntity<Comentario> crearComentario(@RequestBody Comentario comentario) {
        Comentario nuevoComentario = comentarioService.crearComentario(comentario);
        return new ResponseEntity<>(nuevoComentario, HttpStatus.CREATED);
    }

    // POST /api/comentarios/{id}/vote: Gestionar like/dislike de un comentario
    // Espera un cuerpo JSON con userId y tipo: {"userId": "UUID", "tipo": "like" o "dislike"}
    @PostMapping("/{id}/vote")
    public ResponseEntity<?> gestionarVotoComentario(@PathVariable UUID id, @RequestBody Map<String, String> requestBody) {
        String userIdStr = requestBody.get("userId");
        String tipo = requestBody.get("tipo");

        if (userIdStr == null || tipo == null || (!tipo.equals("like") && !tipo.equals("dislike"))) {
            return new ResponseEntity<>("Se requiere 'userId' y 'tipo' ('like' o 'dislike') válidos.", HttpStatus.BAD_REQUEST);
        }

        try {
            UUID userId = UUID.fromString(userIdStr);
            Comentario updatedComentario = comentarioService.gestionarLikeDislike(id, userId, tipo);
            return ResponseEntity.ok(updatedComentario);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>("Formato de UUID de usuario inválido.", HttpStatus.BAD_REQUEST);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
}