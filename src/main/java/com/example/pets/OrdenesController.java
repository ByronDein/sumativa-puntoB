package com.example.pets;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrdenesController {
    private List<Orden> ordenes = new ArrayList<>();

    public OrdenesController() {
        // Inicializar la lista con datos de órdenes y productos
        ordenes.add(new Orden(1, "Carlos Sanchez", "Pendiente",
                new ArrayList<>(Arrays.asList(
                        new Producto(1, "Correa para perro", 15.50),
                        new Producto(2, "Bolsa de croquetas 5kg", 30.00)
                ))));

        ordenes.add(new Orden(2, "Laura Gomez", "Enviada",
                new ArrayList<>(Arrays.asList(
                        new Producto(3, "Juguete para gato", 8.99),
                        new Producto(4, "Arena para gato", 12.00)
                ))));
    }

    @GetMapping("/ordenes")
    public List<Orden> getOrdenes() {
        return ordenes;
    }

    @GetMapping("/ordenes/{idOrden}")
    public ResponseEntity<?> getOrdenById(@PathVariable("idOrden") Integer idOrden) {
        for (Orden orden : ordenes) {
            if (orden.getId() == idOrden) {
                return ResponseEntity.ok(orden);
            }
        }
        Map<String, Object> response = new HashMap<>();
        response.put("id", "no encontrado");
        response.put("message", "No se encontró la orden con ID: " + idOrden + ". Verifique el ID e intente nuevamente.");
        response.put("status", HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @GetMapping("/ordenes/{idOrden}/productos/{idProducto}")
    public ResponseEntity<?> getProductoEnOrden(
            @PathVariable("idOrden") Integer idOrden,
            @PathVariable("idProducto") Integer idProducto) {
        for (Orden orden : ordenes) {
            if (orden.getId() == idOrden) {
                Producto producto = orden.getProductoById(idProducto);
                if (producto != null) {
                    return ResponseEntity.ok(producto);
                }
            }
        }
         Map<String, Object> response = new HashMap<>();
        response.put("id", "no encontrado");
        response.put("message", "No se encontró la orden con ID: " + idOrden + ". Verifique el ID e intente nuevamente.");
        response.put("status", HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @PostMapping("/ordenes/{idOrden}/productos")
    public String addProductoAOrden(@RequestBody Producto producto, @PathVariable("idOrden") Integer idOrden) {
        for (Orden orden : ordenes) {
            if (orden.getId() == idOrden) {
                orden.addProducto(producto);
                return "Producto agregado a la orden con ID: " + idOrden;
            }
        }
        return "Orden no encontrada";
    }
}