package org.example.service;

import org.example.model.Libro;
import org.example.repository.ILibroRepository;

import java.util.List;

public class LibroService implements ILibroService {

    private final ILibroRepository repository;

    public LibroService(ILibroRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean save(Libro libro) {
        if (libro == null) {
            System.out.println("Libro nulo");
            return false;
        }

        if (libro.getIsbn() == null || libro.getIsbn().isBlank()) {
            System.out.println("ISBN inválido");
            return false;
        }

        if (libro.getTitulo() == null || libro.getTitulo().isBlank()) {
            System.out.println("Título inválido");
            return false;
        }

        if (libro.getAutor() == null || libro.getAutor().isBlank()) {
            System.out.println("Autor inválido");
            return false;
        }

        if (repository.findById(libro.getIsbn()) != null) {
            System.out.println("Ya existe un libro con ese ISBN");
            return false;
        }

        return repository.save(libro);
    }

    @Override
    public List<Libro> findAll() {
        return repository.findAll();
    }

    @Override
    public Libro findById(String isbn) {
        if (isbn == null || isbn.isBlank()) {
            System.out.println("ISBN inválido");
            return null;
        }
        return repository.findById(isbn);
    }

    @Override
    public boolean update(Libro libro) {
        if (libro == null) {
            System.out.println("Libro nulo");
            return false;
        }

        if (libro.getIsbn() == null || libro.getIsbn().isBlank()) {
            System.out.println("ISBN inválido");
            return false;
        }

        if (libro.getTitulo() == null || libro.getTitulo().isBlank()) {
            System.out.println("Título inválido");
            return false;
        }

        if (libro.getAutor() == null || libro.getAutor().isBlank()) {
            System.out.println("Autor inválido");
            return false;
        }

        if (libro.getEjemplares() < 0 || libro.getDisponibles() < 0) {
            System.out.println("Cantidades inválidas");
            return false;
        }

        if (libro.getDisponibles() > libro.getEjemplares()) {
            System.out.println("Disponibles no puede ser mayor que ejemplares");
            return false;
        }

        return repository.update(libro);
    }

    @Override
    public boolean delete(String isbn) {
        if (isbn == null || isbn.isBlank()) {
            System.out.println("ISBN inválido");
            return false;
        }
        return repository.delete(isbn);
    }

    @Override
    public List<Libro> findByTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            System.out.println("Título inválido");
            return List.of();
        }
        return repository.findByTitulo(titulo);
    }

    @Override
    public List<Libro> findByAutor(String autor) {
        if (autor == null || autor.isBlank()) {
            System.out.println("Autor inválido");
            return List.of();
        }
        return repository.findByAutor(autor);
    }
}