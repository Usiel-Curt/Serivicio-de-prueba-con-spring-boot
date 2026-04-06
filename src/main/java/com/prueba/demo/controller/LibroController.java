package com.prueba.demo.controller;

import com.prueba.demo.model.Libro;
import com.prueba.demo.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {
    @Autowired
    private LibroService libroService;

    @GetMapping
    public List<Libro> listarLibros() {
        return libroService.obtenerLibros();
    }


    @GetMapping("/{id}")
    public Libro buscarPorId(@PathVariable int id) {
        return libroService.obtenerPorId(id);
    }
}
