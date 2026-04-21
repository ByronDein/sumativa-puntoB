package com.example.pets.service;

import com.example.pets.model.OrdenCompra;
import java.util.List;
import java.util.Optional;

public interface OrdenCompraService {
    List<OrdenCompra> listarTodas();
    Optional<OrdenCompra> buscarPorId(Long id);
    List<OrdenCompra> listarPorEstado(String estado);
    OrdenCompra crearOrden(OrdenCompra orden);
    OrdenCompra actualizarOrden(Long id, OrdenCompra orden);
    void eliminarOrden(Long id);
}
