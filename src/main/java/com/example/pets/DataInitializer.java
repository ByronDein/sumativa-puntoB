package com.example.pets;

import com.example.pets.model.OrdenCompra;
import com.example.pets.model.Producto;
import com.example.pets.repository.OrdenCompraRepository;
import com.example.pets.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private OrdenCompraRepository ordenRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Override
    public void run(String... args) throws Exception {
        // Limpiamos los datos previos
        productoRepository.deleteAll();
        ordenRepository.deleteAll();

        // Creamos 3 Productos sueltos (sin orden) para el catálogo
        Producto p1 = new Producto(null, "Collar de Cuero", 12.99, null);
        Producto p2 = new Producto(null, "Rascador para Gatos", 24.50, null);
        Producto p3 = new Producto(null, "Alimento Premium 5kg", 45.00, null);
        
        productoRepository.save(p1);
        productoRepository.save(p2);
        productoRepository.save(p3);

        // Creamos 3 Órdenes de prueba con productos dentro
        OrdenCompra orden1 = new OrdenCompra(null, "Byron", "PENDIENTE", new ArrayList<>());
        orden1.addProducto(new Producto(null, "Shampoo Canino", 8.50, null));
        
        OrdenCompra orden2 = new OrdenCompra(null, "Marta", "COMPLETADO", new ArrayList<>());
        orden2.addProducto(new Producto(null, "Cepillo removedor de pelo", 14.20, null));

        OrdenCompra orden3 = new OrdenCompra(null, "Carlos", "EN_PROCESO", new ArrayList<>());
        orden3.addProducto(new Producto(null, "Hueso masticable", 3.00, null));
        orden3.addProducto(new Producto(null, "Suplemento Vitamínico", 18.00, null));

        ordenRepository.save(orden1);
        ordenRepository.save(orden2);
        ordenRepository.save(orden3);

        System.out.println("==================================================");
        System.out.println("✅ DATOS DE PRUEBA INICIALIZADOS CON EXITO  ✅");
        System.out.println("==================================================");
    }
}
