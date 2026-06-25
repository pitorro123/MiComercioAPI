package com.example.ComercioAPP.controladores;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ComercioAPP.dto.UsuarioRequestDTO;
import com.example.ComercioAPP.servicios.UsuarioServicio;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuarioControlador {

    private final UsuarioServicio servicio;

    public UsuarioControlador(UsuarioServicio servicio) {
        this.servicio = servicio;
    }

    //2. Activo cada metodo o funcion que se programo en el servicio

    //Para activarlos debo crear una funcion que devuelve 
    //repsuesta al front

    @PostMapping
    public ResponseEntity<?>controlarGuardado(@Valid @RequestBody UsuarioRequestDTO datos){
        return ResponseEntity.status(HttpStatus.OK).body(servicio.guardar_usuario(datos));
    }

    @GetMapping
    public ResponseEntity<?>controlarListado(){
        return ResponseEntity.status(HttpStatus.OK).body(servicio.listar_usuarios());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?>controlarBuscarPorId(@PathVariable UUID id){
        return ResponseEntity.status(HttpStatus.OK).body(servicio.buscar_usuario_por_id(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?>controlarModificar(@PathVariable UUID id, @Valid @RequestBody UsuarioRequestDTO datos){
        return ResponseEntity.status(HttpStatus.OK).body(servicio.modificar_Usuario(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?>controlarEliminar(@PathVariable UUID id){
        return ResponseEntity.status(HttpStatus.OK).body(servicio.eliminar_usuario(id));
    }

}
