package com.example.ComercioAPP.dto;

import java.util.UUID;

public record ProductoResponseDTO(
    UUID id,
    String nombre,
    Integer precio,
    String foto
) {}
