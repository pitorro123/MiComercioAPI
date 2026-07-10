package com.example.ComercioAPP.repositorios;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ComercioAPP.modelos.Pedido;

public interface IPedidoRepositorio extends JpaRepository<Pedido, UUID> {

    List<Pedido> findByFecha(LocalDate fecha);

    List<Pedido> deleteByCostoTotal(Integer costoTotal);

    List<Pedido> findByFechaAndCostoTotal(LocalDate fecha, Integer costoTotal);

}
