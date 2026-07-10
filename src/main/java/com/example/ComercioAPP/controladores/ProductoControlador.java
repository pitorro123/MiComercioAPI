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

import com.example.ComercioAPP.dto.ProductoRequestDTO;
import com.example.ComercioAPP.servicios.ProductoServicio;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoControlador {

    private final ProductoServicio servicio;

    public ProductoControlador(ProductoServicio servicio) {
        this.servicio = servicio;
    }

    @PostMapping
    public ResponseEntity<?> controlarGuardado( @Valid @RequestBody ProductoRequestDTO datos) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.guardar_producto(datos));
    }

    @GetMapping
    public ResponseEntity<?> controlarListado() {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.listar_productos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> controlarBuscarPorId(@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.buscar_producto_por_id(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> controlarModificar(@PathVariable UUID id, @Valid @RequestBody ProductoRequestDTO datos) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.modificar_producto(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> controlarEliminar(@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.eliminar_producto(id));
    }

}
