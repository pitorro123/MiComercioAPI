package com.example.ComercioAPP.servicios;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.ComercioAPP.dto.UsuarioRequestDTO;
import com.example.ComercioAPP.dto.UsuarioResponseDTO;
import com.example.ComercioAPP.modelos.Usuario;
import com.example.ComercioAPP.repositorios.IUsuarioRepositorio;

@Service
public class UsuarioServicio {

    private final IUsuarioRepositorio repositorio;
    private final PasswordEncoder passwordEncoder;

    public UsuarioServicio(IUsuarioRepositorio repositorio, PasswordEncoder passwordEncoder) {
        this.repositorio = repositorio;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioResponseDTO guardar_usuario(UsuarioRequestDTO datos) {
        Usuario entity = toEntity(datos);
        Usuario guardado = repositorio.save(entity);
        return toResponseDTO(guardado);
    }

    public List<UsuarioResponseDTO> listar_usuarios() {
        List<Usuario> entidades = repositorio.findAll();
        return entidades.stream().map(this::toResponseDTO).toList();
    }

    public UsuarioResponseDTO buscar_usuario_por_id(UUID id) {
        Usuario entidad = repositorio.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "El usuario que buscas no existe en BD"));
        return toResponseDTO(entidad);
    }

    public UsuarioResponseDTO modificar_Usuario(UUID id, UsuarioRequestDTO datos) {
        Usuario entidad = repositorio.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "El usuario que quiere modificar no existe en BD"));

        entidad.setNombres(datos.nombres());
        entidad.setContarseña(datos.contarseña());

        Usuario actualizado = repositorio.save(entidad);
        return toResponseDTO(actualizado);
    }

    public boolean eliminar_usuario(UUID id) {
        repositorio.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "El usuario que quiere eliminar no existe en BD"));
        repositorio.deleteById(id);
        return true;
    }

    private Usuario toEntity(UsuarioRequestDTO dto) {
        Usuario u = new Usuario();
        u.setNombres(dto.nombres());
        u.setCorreo(dto.correo());
        u.setContarseña(passwordEncoder.encode(dto.contarseña()));
        return u;
    }

    private UsuarioResponseDTO toResponseDTO(Usuario u) {
        return new UsuarioResponseDTO(u.getId(), u.getNombres(), u.getCorreo());
    }
}
