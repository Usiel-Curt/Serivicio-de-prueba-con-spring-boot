package com.prueba.demo.service;

import com.prueba.demo.model.Libro;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class LibroService {
    private List<Libro> libros = new ArrayList<>();

    public LibroService() {
        libros.add(new Libro(1,"Cien años de soledad","Gabriel García Márquez"));
        libros.add(new Libro(2,"Los 7 maridos de Evelyn Hugo ", "Taylor Jenkins Reid"));
        libros.add(new Libro(3,"El principito","Antoine de Saint-Exupéry"));
        libros.add(new Libro(4,"La biblioteca de la medianoche","Matt Hai"));
    }

    public List<Libro> obtenerLibros() {
        return libros;
    }
    public Libro obtenerPorId(int id) {
        for(Libro l: libros) {
            if(l.getId() == id) {
                return l;
            }
        }
        return null;
    }
}
