package com.example.ComercioAPP.dto;

import java.util.UUID;

public record UsuarioResponseDTO(
    UUID id,
    String nombres,
    String correo
) {}
