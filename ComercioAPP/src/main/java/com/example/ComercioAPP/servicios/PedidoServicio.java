package com.example.ComercioAPP.servicios;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.ComercioAPP.dto.PedidoProductoResponseDTO;
import com.example.ComercioAPP.dto.PedidoRequestDTO;
import com.example.ComercioAPP.dto.PedidoResponseDTO;
import com.example.ComercioAPP.dto.UsuarioResponseDTO;
import com.example.ComercioAPP.modelos.Pedido;
import com.example.ComercioAPP.modelos.PedidoProducto;
import com.example.ComercioAPP.modelos.Producto;
import com.example.ComercioAPP.modelos.Usuario;
import com.example.ComercioAPP.repositorios.IPedidoRepositorio;
import com.example.ComercioAPP.repositorios.IProductoRepositorio;
import com.example.ComercioAPP.repositorios.IUsuarioRepositorio;

@Service
public class PedidoServicio {

    private final IPedidoRepositorio repositorio;
    private final IUsuarioRepositorio usuarioRepositorio;
    private final IProductoRepositorio productoRepositorio;

    public PedidoServicio(IPedidoRepositorio repositorio,
                          IUsuarioRepositorio usuarioRepositorio,
                          IProductoRepositorio productoRepositorio) {
        this.repositorio = repositorio;
        this.usuarioRepositorio = usuarioRepositorio;
        this.productoRepositorio = productoRepositorio;
    }

    public PedidoResponseDTO guardar_pedido(PedidoRequestDTO datos) {
        Pedido entity = toEntity(datos);
        Pedido guardado = repositorio.save(entity);
        return toResponseDTO(guardado);
    }

    public List<PedidoResponseDTO> listar_pedidos() {
        List<Pedido> entidades = repositorio.findAll();
        return entidades.stream().map(this::toResponseDTO).toList();
    }

    public PedidoResponseDTO buscar_pedido_por_id(UUID id) {
        Pedido entidad = repositorio.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "El pedido que buscas no existe en BD"));
        return toResponseDTO(entidad);
    }

    public PedidoResponseDTO modificar_pedido(UUID id, PedidoRequestDTO datos) {
        Pedido entidad = repositorio.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "El pedido que quiere modificar no existe en BD"));

        entidad.setFecha(datos.fecha());
        entidad.setCostoTotal(calcularCostoTotal(datos));

        Pedido actualizado = repositorio.save(entidad);
        return toResponseDTO(actualizado);
    }

    public boolean eliminar_pedido(UUID id) {
        repositorio.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "El pedido que quiere eliminar no existe en BD"));
        repositorio.deleteById(id);
        return true;
    }

    private Pedido toEntity(PedidoRequestDTO dto) {
        Pedido p = new Pedido();
        p.setFecha(dto.fecha());

        Usuario usuario = usuarioRepositorio.findById(dto.usuarioId())
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "El usuario del pedido no existe en BD"));
        p.setUsuario(usuario);

        List<PedidoProducto> productos = dto.productos().stream().map(ppDTO -> {
            Producto producto = productoRepositorio.findById(ppDTO.productoId())
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "El producto con id " + ppDTO.productoId() + " no existe"));

            PedidoProducto pp = new PedidoProducto();
            pp.setPedido(p);
            pp.setProducto(producto);
            pp.setCantidad(ppDTO.cantidad());
            pp.setPrecioUnitario(producto.getPrecio());
            return pp;
        }).toList();

        p.setProductosVendidos(productos);

        int total = productos.stream()
            .mapToInt(pp -> pp.getCantidad() * pp.getPrecioUnitario())
            .sum();
        p.setCostoTotal(total);

        return p;
    }

    private PedidoResponseDTO toResponseDTO(Pedido p) {
        UsuarioResponseDTO usuarioDTO = new UsuarioResponseDTO(
            p.getUsuario().getId(),
            p.getUsuario().getNombres(),
            p.getUsuario().getCorreo()
        );

        List<PedidoProductoResponseDTO> productosDTO = p.getProductosVendidos().stream().map(pp ->
            new PedidoProductoResponseDTO(
                pp.getId(),
                pp.getProducto().getId(),
                pp.getProducto().getNombre(),
                pp.getCantidad(),
                pp.getPrecioUnitario()
            )
        ).toList();

        return new PedidoResponseDTO(
            p.getId(),
            p.getFecha(),
            p.getCostoTotal(),
            usuarioDTO,
            productosDTO
        );
    }

    private int calcularCostoTotal(PedidoRequestDTO dto) {
        return dto.productos().stream()
            .mapToInt(pp -> {
                Producto producto = productoRepositorio.findById(pp.productoId())
                    .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "El producto con id " + pp.productoId() + " no existe"));
                return pp.cantidad() * producto.getPrecio();
            })
            .sum();
    }
}
