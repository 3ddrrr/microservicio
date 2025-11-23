package com.cineforo.microserviciocineforo.service;


import com.cineforo.microserviciocineforo.model.Usuario;
import com.cineforo.microserviciocineforo.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> obtenerPorId(UUID id) {
        return usuarioRepository.findById(id);
    }

    public Usuario crearUsuario(Usuario nuevoUsuario) {
        // Asegura que el timestamp se establezca al crear
        if (nuevoUsuario.getCreatedAt() == null) {
            nuevoUsuario.setCreatedAt(OffsetDateTime.now());
        }
        // Lógica de negocio adicional (ej. validación de email) iría aquí
        return usuarioRepository.save(nuevoUsuario);
    }

    public Usuario actualizarUsuario(UUID id, Usuario detallesUsuario) {
        return usuarioRepository.findById(id).map(usuario -> {
            usuario.setNombre(detallesUsuario.getNombre());
            usuario.setGeneroFavorito(detallesUsuario.getGeneroFavorito());
            usuario.setFotoPerfilUrl(detallesUsuario.getFotoPerfilUrl());
            // El email y el rol no deberían actualizarse fácilmente
            return usuarioRepository.save(usuario);
        }).orElseThrow(() -> new RuntimeException("Usuario no encontrado con id " + id));
    }

    public void eliminarUsuario(UUID id) {
        usuarioRepository.deleteById(id);
    }
}