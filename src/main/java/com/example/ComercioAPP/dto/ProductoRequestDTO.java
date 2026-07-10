package com.example.ComercioAPP.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ProductoRequestDTO(
    @NotBlank @Size(min = 2) String nombre,
    @NotNull @Positive Integer precio,
    @NotBlank String foto
) {}
