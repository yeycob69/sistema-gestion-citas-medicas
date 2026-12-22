package edu.pe.unamba.citas.controller;

import edu.pe.unamba.citas.dto.AuthResponse;
import edu.pe.unamba.citas.dto.LoginRequest;
import edu.pe.unamba.citas.exception.BadRequestException;
import edu.pe.unamba.citas.model.Usuario;
import edu.pe.unamba.citas.repository.UsuarioRepository;
import edu.pe.unamba.citas.service.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(UsuarioRepository usuarioRepository,
                          PasswordEncoder passwordEncoder,
                          JwtService jwtService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        Usuario usuario = usuarioRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BadRequestException("Usuario o contrasena incorrectos"));

        if (!passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {
            throw new BadRequestException("Usuario o contrasena incorrectos");
        }

        return ResponseEntity.ok(jwtService.crearRespuestaAuth(usuario));
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refrescar(@RequestHeader("Authorization") String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new BadRequestException("Token no proporcionado");
        }
        String token = authHeader.substring(7);
        return ResponseEntity.ok(jwtService.refrescarToken(token));
    }
}
