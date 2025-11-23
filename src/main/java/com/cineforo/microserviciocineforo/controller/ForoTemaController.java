package com.cineforo.microserviciocineforo.controller;


import com.cineforo.microserviciocineforo.model.ForoTema;

import com.cineforo.microserviciocineforo.service.ForoTemaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/foro/temas")
public class ForoTemaController {

    @Autowired
    private ForoTemaService temaService;

    // GET /api/foro/temas: Listar todos los temas
    @GetMapping
    public List<ForoTema> listarTemas() {
        return temaService.listarTodos();
    }

    // GET /api/foro/temas/{id}: Obtener tema por ID
    @GetMapping("/{id}")
    public ResponseEntity<ForoTema> obtenerTemaPorId(@PathVariable UUID id) {
        return temaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST /api/foro/temas: Crear nuevo tema
    @PostMapping
    public ForoTema crearTema(@RequestBody ForoTema tema) {
        return temaService.crearTema(tema);
    }

    // POST /api/foro/temas/{id}/like: Dar like a un tema
    // Espera un cuerpo JSON con el user_id: {"userId": "UUID_DEL_USUARIO"}
    @PostMapping("/{id}/like")
    public ResponseEntity<?> darLikeATema(@PathVariable UUID id, @RequestBody Map<String, UUID> requestBody) {
        UUID userId = requestBody.get("userId");
        if (userId == null) {
            return new ResponseEntity<>("Se requiere el 'userId' en el cuerpo de la petición.", HttpStatus.BAD_REQUEST);
        }
        try {
            ForoTema updatedTema = temaService.darLike(id, userId);
            return ResponseEntity.ok(updatedTema);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT); // Conflicto si el like ya existe
        }
    }

    // DELETE /api/foro/temas/{id}/like/{userId}: Quitar like
    @DeleteMapping("/{id}/like/{userId}")
    public ResponseEntity<ForoTema> quitarLikeATema(@PathVariable UUID id, @PathVariable UUID userId) {
        try {
            ForoTema updatedTema = temaService.quitarLike(id, userId);
            return ResponseEntity.ok(updatedTema);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build(); // No existe el tema o el like a eliminar
        }
    }
}