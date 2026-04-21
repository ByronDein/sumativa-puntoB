package com.example.pets.service;

import com.example.pets.model.OrdenCompra;
import com.example.pets.repository.OrdenCompraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class OrdenCompraServiceImpl implements OrdenCompraService {

    @Autowired
    private OrdenCompraRepository repository;

    @Override
    public List<OrdenCompra> listarTodas() {
        return repository.findAll();
    }

    @Override
    public Optional<OrdenCompra> buscarPorId(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<OrdenCompra> listarPorEstado(String estado) {
        return repository.findByEstado(estado);
    }

    @Override
    public OrdenCompra crearOrden(OrdenCompra orden) {
        if (orden.getEstado() == null || orden.getEstado().isEmpty()) {
            orden.setEstado("PENDIENTE");
        }
        if (orden.getProductos() != null) {
            orden.getProductos().forEach(p -> p.setOrden(orden));
        }
        return repository.save(orden);
    }

    @Override
    public OrdenCompra actualizarOrden(Long id, OrdenCompra ordenDetails) {
        return repository.findById(id).map(o -> {
            o.setCliente(ordenDetails.getCliente());
            o.setEstado(ordenDetails.getEstado());
            if (ordenDetails.getProductos() != null) {
                o.getProductos().clear();
                ordenDetails.getProductos().forEach(p -> {
                    p.setOrden(o);
                    o.getProductos().add(p);
                });
            }
            return repository.save(o);
        }).orElseThrow(() -> new RuntimeException("Orden no encontrada con ID: " + id));
    }

    @Override
    public void eliminarOrden(Long id) {
        repository.deleteById(id);
    }
}