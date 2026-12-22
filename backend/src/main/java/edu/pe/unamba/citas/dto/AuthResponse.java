package edu.pe.unamba.citas.dto;

import java.util.Date;

public class AuthResponse {
    private String token;
    private String username;
    private String rol;
    private Date emitidoEn;
    private Date expiraEn;

    public AuthResponse(String token, String username, String rol, Date emitidoEn, Date expiraEn) {
        this.token = token;
        this.username = username;
        this.rol = rol;
        this.emitidoEn = emitidoEn;
        this.expiraEn = expiraEn;
    }

    public String getToken() {
        return token;
    }

    public String getUsername() {
        return username;
    }

    public String getRol() {
        return rol;
    }

    public Date getEmitidoEn() {
        return emitidoEn;
    }

    public Date getExpiraEn() {
        return expiraEn;
    }
}
