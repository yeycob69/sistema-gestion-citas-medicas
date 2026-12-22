package edu.pe.unamba.citas.service;

import edu.pe.unamba.citas.dto.AuthResponse;
import edu.pe.unamba.citas.model.Usuario;
import edu.pe.unamba.citas.repository.UsuarioRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secretKey;

    @Value("${jwt.expiration:3600000}")
    private long expirationTime;

    private final UsuarioRepository usuarioRepository;

    public JwtService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }

    public AuthResponse crearRespuestaAuth(Usuario usuario) {
        Date emision = new Date(System.currentTimeMillis());
        Date expiracion = new Date(emision.getTime() + expirationTime);

        Map<String, Object> claims = new HashMap<>();
        claims.put("rol", usuario.getRol());
        claims.put("idUsuario", usuario.getId());

        String token = Jwts.builder()
                .claims(claims)
                .subject(usuario.getUsername())
                .issuedAt(emision)
                .expiration(expiracion)
                .signWith(getSigningKey())
                .compact();

        return new AuthResponse(token, usuario.getUsername(), usuario.getRol(), emision, expiracion);
    }

    public AuthResponse refrescarToken(String tokenAntiguo) {
        String username = extraerUsername(tokenAntiguo);
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado para renovar el token"));
        return crearRespuestaAuth(usuario);
    }

    public String extraerUsername(String token) {
        try {
            return parseClaims(token).getSubject();
        } catch (ExpiredJwtException e) {
            return e.getClaims().getSubject();
        }
    }

    public String extraerRol(String token) {
        try {
            Object rol = parseClaims(token).get("rol");
            return rol != null ? rol.toString() : "";
        } catch (ExpiredJwtException e) {
            Object rol = e.getClaims().get("rol");
            return rol != null ? rol.toString() : "";
        }
    }

    public void validarToken(String token) {
        parseClaims(token);
    }

    private Claims parseClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
