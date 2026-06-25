package com.example.ComercioAPP.repositorios;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ComercioAPP.modelos.PedidoProducto;

/**
 * Repositorio de PedidoProducto.
 * Se eliminaron las anotaciones @Repository porque Spring Data JPA
 * crea automáticamente los beans para las interfaces que extienden JpaRepository.
 *
 * No necesita métodos personalizados: JpaRepository ya proporciona
 * findAll(), findById(), save(), deleteById(), etc.
 * Si en el futuro se necesitan consultas específicas, se agregan aquí.
 */
public interface IPedidoProductoRepositorio extends JpaRepository<PedidoProducto, UUID> {

}
