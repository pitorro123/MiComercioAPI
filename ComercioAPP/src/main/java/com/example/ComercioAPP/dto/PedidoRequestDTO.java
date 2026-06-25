package com.example.ComercioAPP.dto;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PedidoRequestDTO(
    @NotNull LocalDate fecha,
    @NotNull UUID usuarioId,
    @NotNull @Size(min = 1) List<PedidoProductoRequestDTO> productos
) {}
