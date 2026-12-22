package edu.pe.unamba.citas.service;

import edu.pe.unamba.citas.exception.BadRequestException;
import edu.pe.unamba.citas.exception.ResourceNotFoundException;
import edu.pe.unamba.citas.model.Usuario;
import edu.pe.unamba.citas.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public Usuario obtenerPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario con ID " + id + " no encontrado"));
    }

    public Usuario guardar(Usuario usuario) {
        if (usuario.getUsername() == null || usuario.getUsername().isBlank()) {
            throw new BadRequestException("El nombre de usuario es obligatorio");
        }
        if (usuarioRepository.existsByUsername(usuario.getUsername())) {
            throw new BadRequestException("El usuario '" + usuario.getUsername() + "' ya existe");
        }
        if (usuario.getPassword() == null || usuario.getPassword().isBlank()) {
            throw new BadRequestException("La contrasena es obligatoria");
        }
        if (usuario.getRol() == null || usuario.getRol().isBlank()) {
            usuario.setRol("USER");
        }
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        return usuarioRepository.save(usuario);
    }

    public Usuario actualizar(Long id, Usuario datos) {
        Usuario existente = obtenerPorId(id);
        if (datos.getUsername() != null && !datos.getUsername().isBlank()) {
            existente.setUsername(datos.getUsername());
        }
        if (datos.getRol() != null && !datos.getRol().isBlank()) {
            existente.setRol(datos.getRol());
        }
        if (datos.getPassword() != null && !datos.getPassword().isBlank()) {
            existente.setPassword(passwordEncoder.encode(datos.getPassword()));
        }
        return usuarioRepository.save(existente);
    }

    public void eliminar(Long id) {
        Usuario existente = obtenerPorId(id);
        usuarioRepository.delete(existente);
    }
}
