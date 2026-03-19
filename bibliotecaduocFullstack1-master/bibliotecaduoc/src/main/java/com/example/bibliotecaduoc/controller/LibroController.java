package com.example.bibliotecaduoc.controller;

import com.example.bibliotecaduoc.model.Libro;
import com.example.bibliotecaduoc.services.Libroservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/libros")


public class LibroController {

    @Autowired
    private Libroservice libroservice;

    @GetMapping
    public List<Libro> listarLibros(){
        return libroservice.getLibros();
    }
    @PostMapping
    public Libro agregarLibro(@RequestBody Libro libro){
        return libroservice.saveLibro(libro);
    }

    @GetMapping("{id}")
    public Libro buscarLibro(@PathVariable int id){
        return libroservice.getLibroId(id);

    }

    @PutMapping("{id}")
    public Libro actualizarLibro(@PathVariable int id, @RequestBody Libro libro){
        return libroservice.updateLibro(libro);
    }
    @DeleteMapping("{id}")
    public String eliminarLibro(@PathVariable int id){
        return  libroservice.deleteLibro(id);
    }
}
