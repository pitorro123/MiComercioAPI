package com.example.ComercioAPP.dto;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record PedidoResponseDTO(
    UUID id,
    LocalDate fecha,
    Integer costoTotal,
    UsuarioResponseDTO usuario,
    List<PedidoProductoResponseDTO> productosVendidos
) {}
