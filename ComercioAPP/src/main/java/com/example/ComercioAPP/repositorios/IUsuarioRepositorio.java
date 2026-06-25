package com.example.ComercioAPP.repositorios;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ComercioAPP.modelos.Usuario;

/**
 * Repositorio de Usuario.
 * Se eliminaron las anotaciones @Repository porque Spring Data JPA
 * crea automáticamente los beans para las interfaces que extienden JpaRepository.
 *
 * Métodos personalizados añadidos para búsquedas específicas.
 */
public interface IUsuarioRepositorio extends JpaRepository<Usuario, UUID> {

    List<Usuario> findByNombres(String nombres);

    Optional<Usuario> findByCorreo(String correo);

}
