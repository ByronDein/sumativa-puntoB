package com.example.pets.controller;

import com.example.pets.exception.ResourceNotFoundException;
import com.example.pets.model.OrdenCompra;
import com.example.pets.service.OrdenCompraService;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/ordenes")
@Slf4j
public class OrdenCompraController {

    @Autowired
    private OrdenCompraService service;

    @GetMapping
    public CollectionModel<EntityModel<OrdenCompra>> listarTodas() {
        log.info("Listando todas las ordenes de compra");
        List<EntityModel<OrdenCompra>> ordenes = service.listarTodas().stream()
                .map(this::toModel)
                .collect(Collectors.toList());

        return CollectionModel.of(ordenes,
                linkTo(methodOn(OrdenCompraController.class).listarTodas()).withSelfRel());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<OrdenCompra>> obtenerPorId(@PathVariable Long id) {
        log.info("Buscando orden con ID: {}", id);
        return service.buscarPorId(id)
                .map(orden -> ResponseEntity.ok(toModel(orden)))
                .orElseThrow(() -> {
                    log.error("Orden no encontrada: {}", id);
                    return new ResourceNotFoundException("No se encontro la orden con id: " + id);
                });
    }

    @GetMapping("/estado")
    public CollectionModel<EntityModel<OrdenCompra>> listarPorEstado(@RequestParam String estado) {
        log.info("Filtrando ordenes por estado: {}", estado);
        List<EntityModel<OrdenCompra>> ordenes = service.listarPorEstado(estado).stream()
                .map(this::toModel)
                .collect(Collectors.toList());

        return CollectionModel.of(ordenes,
                linkTo(methodOn(OrdenCompraController.class).listarPorEstado(estado)).withSelfRel(),
                linkTo(methodOn(OrdenCompraController.class).listarTodas()).withRel("ordenes"));
    }

    @PostMapping
    public ResponseEntity<OrdenCompra> crearOrden(@Valid @RequestBody OrdenCompra orden) {
        log.info("Creando nueva orden para el cliente: {}", orden.getCliente());
        OrdenCompra nuevaOrden = service.crearOrden(orden);
        return new ResponseEntity<>(nuevaOrden, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrdenCompra> actualizarOrden(@PathVariable Long id, @Valid @RequestBody OrdenCompra orden) {
        log.info("Actualizando orden ID: {}", id);
        return ResponseEntity.ok(service.actualizarOrden(id, orden));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarOrden(@PathVariable Long id) {
        log.info("Eliminando orden ID: {}", id);
        service.eliminarOrden(id);
        return ResponseEntity.noContent().build();
    }

    private EntityModel<OrdenCompra> toModel(OrdenCompra orden) {
        return EntityModel.of(orden,
                linkTo(methodOn(OrdenCompraController.class).obtenerPorId(orden.getId())).withSelfRel(),
                linkTo(methodOn(OrdenCompraController.class).listarTodas()).withRel("ordenes"));
    }
}
