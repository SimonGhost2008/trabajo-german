package com.example.tiendaya.dto;

import com.example.tiendaya.model.Usuario;

/**
 * Datos del usuario que SÍ se devuelven al cliente.
 * Fíjate que NO tiene la contraseña (ni siquiera el hash).
 */
public class UsuarioResponse {

    private Long id;
    private String nombres;
    private String apellidos;
    private String email;
    private String rol;

    public UsuarioResponse(Usuario usuario) {
        this.id = usuario.getId();
        this.nombres = usuario.getNombres();
        this.apellidos = usuario.getApellidos();
        this.email = usuario.getEmail();
        this.rol = usuario.getRol();
    }

    public Long getId() { return id; }
    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
    public String getEmail() { return email; }
    public String getRol() { return rol; }
}
