package com.example.tiendaya.service;

import com.example.tiendaya.dto.LoginRequest;
import com.example.tiendaya.dto.RegistroRequest;
import com.example.tiendaya.dto.UsuarioResponse;
import com.example.tiendaya.model.Usuario;
import com.example.tiendaya.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 * Capa de servicio: aquí vive la lógica de negocio (validaciones, encriptar, etc.).
 * El controlador solo recibe la petición y llama a este servicio.
 */
@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    // Inyección de dependencias por constructor: Spring nos entrega los objetos.
    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioResponse registrar(RegistroRequest datos) {
        // 1. Verificar que el email no esté repetido
        if (usuarioRepository.existsByEmail(datos.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un usuario con ese email");
        }

        // 2. Crear el usuario y ENCRIPTAR la contraseña antes de guardarla
        Usuario usuario = new Usuario();
        usuario.setNombres(datos.getNombres());
        usuario.setApellidos(datos.getApellidos());
        usuario.setEmail(datos.getEmail());
        usuario.setContrasena(passwordEncoder.encode(datos.getContrasena()));
        usuario.setRol("cliente");

        // 3. Guardar en la base de datos y devolver SIN la contraseña
        return new UsuarioResponse(usuarioRepository.save(usuario));
    }

    public UsuarioResponse login(LoginRequest datos) {
        // 1. Verificamos el email
        Usuario usuario = usuarioRepository.findByEmail(datos.getEmail())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));

        // 2. Verificamos la contraseña: matches() hashea lo que llegó y lo compara con el hash guardado
        if (!passwordEncoder.matches(datos.getContrasena(), usuario.getContrasena())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas");
        }

        return new UsuarioResponse(usuario);
    }
}
