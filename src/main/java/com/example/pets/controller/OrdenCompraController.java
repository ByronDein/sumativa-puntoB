package com.example.pets.controller;

import com.example.pets.model.OrdenCompra;
import com.example.pets.service.OrdenCompraService;
import com.example.pets.exception.ResourceNotFoundException;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/ordenes")
@Slf4j
public class OrdenCompraController {

    @Autowired
    private OrdenCompraService service;

    @GetMapping
    public List<OrdenCompra> listarTodas() {
        log.info("Listando todas las órdenes de compra");
        return service.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrdenCompra> obtenerPorId(@PathVariable Long id) {
        log.info("Buscando orden con ID: {}", id);
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> {
                    log.error("Orden no encontrada: {}", id);
                    return new ResourceNotFoundException("No se encontró la orden con id: " + id);
                });
    }

    @GetMapping("/estado")
    public List<OrdenCompra> listarPorEstado(@RequestParam String estado) {
        log.info("Filtrando órdenes por estado: {}", estado);
        return service.listarPorEstado(estado);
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
}