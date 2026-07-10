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
import jakarta.validation.Valid;

import com.example.ComercioAPP.dto.PedidoRequestDTO;
import com.example.ComercioAPP.servicios.PedidoServicio;

@RestController
@RequestMapping("/api/v1/pedidos")
public class PedidosControlador {

    private final PedidoServicio servicio;

    public PedidosControlador(PedidoServicio servicio) {
        this.servicio = servicio;
    }

    @PostMapping
    public ResponseEntity<?> controlarGuardado( @Valid @RequestBody PedidoRequestDTO datos) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.guardar_pedido(datos));
    }

    @GetMapping
    public ResponseEntity<?> controlarListado() {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.listar_pedidos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> controlarBuscarPorId(@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.buscar_pedido_por_id(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> controlarModificar(@PathVariable UUID id, @Valid @RequestBody PedidoRequestDTO datos) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.modificar_pedido(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> controlarEliminar(@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.eliminar_pedido(id));
    }

}
