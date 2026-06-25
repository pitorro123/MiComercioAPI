package com.example.ComercioAPP.controladores;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.ComercioAPP.dto.LoginRequestDTO;
import com.example.ComercioAPP.dto.UsuarioRequestDTO;
import com.example.ComercioAPP.dto.UsuarioResponseDTO;
import com.example.ComercioAPP.repositorios.IUsuarioRepositorio;
import com.example.ComercioAPP.seguridad.JwtUtil;
import com.example.ComercioAPP.servicios.UsuarioServicio;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthControlador {

    private final UsuarioServicio usuarioServicio;
    private final IUsuarioRepositorio usuarioRepositorio;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public AuthControlador(UsuarioServicio usuarioServicio,
                           IUsuarioRepositorio usuarioRepositorio,
                           JwtUtil jwtUtil,
                           PasswordEncoder passwordEncoder) {
        this.usuarioServicio = usuarioServicio;
        this.usuarioRepositorio = usuarioRepositorio;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/registro")
    public ResponseEntity<UsuarioResponseDTO> registro(@Valid @RequestBody UsuarioRequestDTO datos) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(usuarioServicio.guardar_usuario(datos));
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@Valid @RequestBody LoginRequestDTO datos) {
        var usuario = usuarioRepositorio.findByCorreo(datos.correo())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Credenciales inválidas"));

        if (!passwordEncoder.matches(datos.contrasena(), usuario.getContarseña())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Credenciales inválidas");
        }

        String token = jwtUtil.generarToken(usuario.getCorreo());
        return ResponseEntity.ok(Map.of("token", token));
    }
}
