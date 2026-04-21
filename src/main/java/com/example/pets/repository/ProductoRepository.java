package com.example.pets.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.pets.model.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}