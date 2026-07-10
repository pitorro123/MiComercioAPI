package com.example.ComercioAPP.repositorios;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ComercioAPP.modelos.Producto;

public interface IProductoRepositorio extends JpaRepository<Producto, UUID> {

    List<Producto> findByNombre(String nombre);

    List<Producto> findByPrecioBetween(Integer min, Integer max);

}
