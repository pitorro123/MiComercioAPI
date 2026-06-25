package com.example.ComercioAPP.repositorios;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ComercioAPP.modelos.Producto;

/**
 * Repositorio de Producto.
 * Se eliminaron las anotaciones @Repository porque Spring Data JPA
 * crea automáticamente los beans para las interfaces que extienden JpaRepository.
 *
 * No necesita métodos personalizados: JpaRepository ya proporciona
 * findAll(), findById(), save(), deleteById(), etc.
 */
public interface IProductoRepositorio extends JpaRepository<Producto, UUID> {

}
