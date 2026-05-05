package com.example.pets.repository;

import com.example.pets.model.OrdenCompra;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
class OrdenCompraRepositoryTest {

    @Autowired
    private OrdenCompraRepository ordenCompraRepository;

    @Test
    void findByEstadoRetornaOrdenesFiltradas() {
        OrdenCompra orden = new OrdenCompra();
        orden.setCliente("Cliente Repository Test");
        orden.setEstado("PENDIENTE");

        OrdenCompra guardada = ordenCompraRepository.save(orden);
        List<OrdenCompra> resultado = ordenCompraRepository.findByEstado("PENDIENTE");

        assertNotNull(guardada.getId());
        assertTrue(resultado.stream().anyMatch(o -> "Cliente Repository Test".equals(o.getCliente())));
    }
}
