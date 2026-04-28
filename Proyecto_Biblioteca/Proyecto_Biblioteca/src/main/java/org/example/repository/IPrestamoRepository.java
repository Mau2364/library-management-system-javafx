package org.example.repository;

import org.example.model.Prestamo;

import java.util.List;

public interface IPrestamoRepository {
    boolean save(Prestamo prestamo);
    List<Prestamo> findAll();
    Prestamo findById(int id);
    boolean update(Prestamo prestamo);
    boolean delete(int id);

    List<Prestamo> findPrestamosActivos();
    List<Prestamo> findHistorialBySocioId(int socioId);
}