package com.example.pets;

import java.util.List;

public class Orden {
    private Integer id;
    private String cliente;
    private String estado;
    private List<Producto> productos;

    public Orden() {}

    public Orden(Integer id, String cliente, String estado, List<Producto> productos) {
        this.id = id;
        this.cliente = cliente;
        this.estado = estado;
        this.productos = productos;
    }

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    public String getCliente() {
        return cliente;
    }
    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<Producto> getProductos() {
        return productos;
    }
    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }

    public Producto getProductoById(Integer idProducto) {
        if (productos != null) {
            for (Producto producto : productos) {
                if (producto.getId().equals(idProducto)) {
                    return producto;
                }
            }
        }
        return null;
    }

    public void addProducto(Producto producto) {
        if (this.productos != null) {
            this.productos.add(producto);
        }
    }
}