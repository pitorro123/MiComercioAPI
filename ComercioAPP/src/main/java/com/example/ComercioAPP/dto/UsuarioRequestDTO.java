package com.example.ComercioAPP.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioRequestDTO(
    @NotBlank String nombres,
    @NotBlank @Email String correo,
    @NotBlank @Size(min = 6) String contarseña
) {}
