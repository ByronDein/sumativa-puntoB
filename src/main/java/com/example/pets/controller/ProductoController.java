package com.example.pets.controller;

import com.example.pets.model.Producto;
import com.example.pets.service.ProductoService;
import com.example.pets.exception.ResourceNotFoundException;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")
@Slf4j
public class ProductoController {

    @Autowired
    private ProductoService service;

    @GetMapping
    public List<Producto> listarTodos() {
        log.info("Listando todos los productos");
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerPorId(@PathVariable Long id) {
        log.info("Buscando producto con ID: {}", id);
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> {
                    log.error("Producto no encontrado: {}", id);
                    return new ResourceNotFoundException("No se encontró el producto con id: " + id);
                });
    }

    @PostMapping
    public ResponseEntity<Producto> crearProducto(@Valid @RequestBody Producto producto) {
        log.info("Creando nuevo producto: {}", producto.getNombre());
        Producto nuevoProducto = service.crearProducto(producto);
        return new ResponseEntity<>(nuevoProducto, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizarProducto(@PathVariable Long id, @Valid @RequestBody Producto producto) {
        log.info("Actualizando producto ID: {}", id);
        return ResponseEntity.ok(service.actualizarProducto(id, producto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        log.info("Eliminando producto ID: {}", id);
        service.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }
}
