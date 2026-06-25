package com.example.ComercioAPP.dto;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record PedidoProductoRequestDTO(
    @NotNull UUID productoId,
    @NotNull @Positive Integer cantidad
) {}
