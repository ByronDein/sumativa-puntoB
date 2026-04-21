package com.example.pets.service;

import com.example.pets.model.Producto;
import com.example.pets.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {

    @Autowired
    private ProductoRepository repository;

    @Override
    public List<Producto> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Optional<Producto> buscarPorId(Long id) {
        return repository.findById(id);
    }

    @Override
    public Producto crearProducto(Producto producto) {
        return repository.save(producto);
    }

    @Override
    public Producto actualizarProducto(Long id, Producto productoDetails) {
        return repository.findById(id).map(p -> {
            p.setNombre(productoDetails.getNombre());
            p.setPrecio(productoDetails.getPrecio());
            // No actualizamos la orden aquí, solo datos del producto mismo
            return repository.save(p);
        }).orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
    }

    @Override
    public void eliminarProducto(Long id) {
        repository.deleteById(id);
    }
}
