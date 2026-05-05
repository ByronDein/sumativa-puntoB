package com.example.pets.controller;

import com.example.pets.exception.ResourceNotFoundException;
import com.example.pets.model.Producto;
import com.example.pets.service.ProductoService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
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

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/productos")
@Slf4j
public class ProductoController {

    @Autowired
    private ProductoService service;

    @GetMapping
    public CollectionModel<EntityModel<Producto>> listarTodos() {
        log.info("Listando todos los productos");
        List<EntityModel<Producto>> productos = service.listarTodos().stream()
                .map(this::toModel)
                .collect(Collectors.toList());

        return CollectionModel.of(productos,
                linkTo(methodOn(ProductoController.class).listarTodos()).withSelfRel());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<Producto>> obtenerPorId(@PathVariable Long id) {
        log.info("Buscando producto con ID: {}", id);
        return service.buscarPorId(id)
                .map(producto -> ResponseEntity.ok(toModel(producto)))
                .orElseThrow(() -> {
                    log.error("Producto no encontrado: {}", id);
                    return new ResourceNotFoundException("No se encontro el producto con id: " + id);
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

    private EntityModel<Producto> toModel(Producto producto) {
        return EntityModel.of(producto,
                linkTo(methodOn(ProductoController.class).obtenerPorId(producto.getId())).withSelfRel(),
                linkTo(methodOn(ProductoController.class).listarTodos()).withRel("productos"));
    }
}
