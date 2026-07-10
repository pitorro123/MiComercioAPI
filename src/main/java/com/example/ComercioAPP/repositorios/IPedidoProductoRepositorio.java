package com.example.ComercioAPP.repositorios;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ComercioAPP.modelos.PedidoProducto;

public interface IPedidoProductoRepositorio extends JpaRepository<PedidoProducto, UUID> {

    List<PedidoProducto> findByPedidoId(UUID pedidoId);

    List<PedidoProducto> findByProductoId(UUID productoId);

}
