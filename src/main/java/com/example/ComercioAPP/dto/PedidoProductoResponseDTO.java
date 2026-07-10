package com.example.ComercioAPP.dto;

import java.util.UUID;

public record PedidoProductoResponseDTO(
    UUID id,
    UUID productoId,
    String productoNombre,
    Integer cantidad,
    Integer precioUnitario
) {}
