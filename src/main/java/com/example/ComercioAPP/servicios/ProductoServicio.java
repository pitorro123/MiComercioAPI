package com.example.ComercioAPP.servicios;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.ComercioAPP.dto.ProductoRequestDTO;
import com.example.ComercioAPP.dto.ProductoResponseDTO;
import com.example.ComercioAPP.modelos.Producto;
import com.example.ComercioAPP.repositorios.IProductoRepositorio;

@Service
public class ProductoServicio {

    private final IProductoRepositorio repositorio;

    public ProductoServicio(IProductoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public ProductoResponseDTO guardar_producto(ProductoRequestDTO datos) {
        Producto entity = toEntity(datos);
        Producto guardado = repositorio.save(entity);
        return toResponseDTO(guardado);
    }

    public List<ProductoResponseDTO> listar_productos() {
        List<Producto> entidades = repositorio.findAll();
        return entidades.stream().map(this::toResponseDTO).toList();
    }

    public ProductoResponseDTO buscar_producto_por_id(UUID id) {
        Producto entidad = repositorio.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "El producto que buscas no existe en BD"));
        return toResponseDTO(entidad);
    }

    public ProductoResponseDTO modificar_producto(UUID id, ProductoRequestDTO datos) {
        Producto entidad = repositorio.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "El producto que quiere modificar no existe en BD"));

        entidad.setNombre(datos.nombre());
        entidad.setPrecio(datos.precio());
        entidad.setFoto(datos.foto());

        Producto actualizado = repositorio.save(entidad);
        return toResponseDTO(actualizado);
    }

    public boolean eliminar_producto(UUID id) {
        repositorio.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "El producto que quiere eliminar no existe en BD"));
        repositorio.deleteById(id);
        return true;
    }

    private Producto toEntity(ProductoRequestDTO dto) {
        Producto p = new Producto();
        p.setNombre(dto.nombre());
        p.setPrecio(dto.precio());
        p.setFoto(dto.foto());
        return p;
    }

    private ProductoResponseDTO toResponseDTO(Producto p) {
        return new ProductoResponseDTO(p.getId(), p.getNombre(), p.getPrecio(), p.getFoto());
    }
}
