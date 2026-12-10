package com.example.tiendaya.repository;

import com.example.tiendaya.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Capa de acceso a datos. Spring crea la implementación sola:
 * save, findAll, findById, deleteById, etc. ya vienen incluidos.
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Spring entiende el nombre del método y crea la consulta SQL:
    // SELECT * FROM usuarios WHERE email = ?
    Optional<Usuario> findByEmail(String email);

    boolean existsByEmail(String email);
}
