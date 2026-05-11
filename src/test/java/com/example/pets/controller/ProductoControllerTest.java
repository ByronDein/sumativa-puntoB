package com.example.pets.controller;

import com.example.pets.exception.GlobalExceptionHandler;
import com.example.pets.model.Producto;
import com.example.pets.service.ProductoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductoController.class)
@Import(GlobalExceptionHandler.class)
class ProductoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductoService productoService;

    @Test
    void obtenerPorIdRetornaJsonConLinksHateoas() throws Exception {
        Producto producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Collar");
        producto.setPrecio(12990.0);

        when(productoService.buscarPorId(1L)).thenReturn(Optional.of(producto));

        mockMvc.perform(get("/productos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Collar"))
                .andExpect(jsonPath("$._links.self.href", containsString("/productos/1")));
    }

    @Test
    void obtenerPorIdRetornaNotFoundCuandoNoExiste() throws Exception {
        when(productoService.buscarPorId(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/productos/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message", containsString("No se encontro")));
    }

    @Test
    void listarTodosRetornaColeccionConLinkSelf() throws Exception {
        Producto producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Collar");
        producto.setPrecio(12990.0);

        when(productoService.listarTodos()).thenReturn(java.util.List.of(producto));

        mockMvc.perform(get("/productos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$._embedded..nombre", org.hamcrest.Matchers.hasItem("Collar")))
                .andExpect(jsonPath("$._links.self.href", containsString("/productos")));
    }

    @Test
    void crearProductoRetornaCreatedConBody() throws Exception {
        Producto producto = new Producto();
        producto.setId(10L);
        producto.setNombre("Correa");
        producto.setPrecio(15990.0);

        when(productoService.crearProducto(org.mockito.ArgumentMatchers.any(Producto.class))).thenReturn(producto);

        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post("/productos")
                        .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                        .content("{\"nombre\":\"Correa\",\"precio\":15990.0}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(10))
                .andExpect(jsonPath("$.nombre").value("Correa"))
                .andExpect(jsonPath("$.precio").value(15990.0));
    }
}
