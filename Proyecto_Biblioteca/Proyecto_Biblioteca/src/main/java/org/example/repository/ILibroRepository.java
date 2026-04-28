package org.example.repository;

import org.example.model.Libro;

import java.util.List;

public interface ILibroRepository {
    boolean save(Libro libro);
    List<Libro> findAll();
    Libro findById(String isbn);
    boolean update(Libro libro);
    boolean delete(String isbn);

    List<Libro> findByTitulo(String titulo);
    List<Libro> findByAutor(String autor);
}