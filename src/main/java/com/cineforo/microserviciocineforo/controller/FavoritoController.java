package com.cineforo.microserviciocineforo.controller;


import com.cineforo.microserviciocineforo.model.Favorito;
import com.cineforo.microserviciocineforo.service.FavoritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/favoritos")
public class FavoritoController {

    @Autowired
    private FavoritoService favoritoService;

    // GET /api/favoritos/usuario/{userId}: Obtener favoritos por usuario
    @GetMapping("/usuario/{userId}")
    public List<Favorito> obtenerFavoritosPorUsuario(@PathVariable UUID userId) {
        return favoritoService.obtenerFavoritosPorUsuario(userId);
    }

    // POST /api/favoritos: Agregar nuevo favorito
    @PostMapping
    public ResponseEntity<?> agregarFavorito(@RequestBody Favorito favorito) {
        try {
            Favorito nuevoFavorito = favoritoService.agregarFavorito(favorito);
            return new ResponseEntity<>(nuevoFavorito, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            // Maneja el error de "ya existe" (lógica de negocio)
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }
    }

    // DELETE /api/favoritos/{id}: Eliminar favorito
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarFavorito(@PathVariable UUID id) {
        favoritoService.eliminarFavorito(id);
        return ResponseEntity.noContent().build();
    }
}