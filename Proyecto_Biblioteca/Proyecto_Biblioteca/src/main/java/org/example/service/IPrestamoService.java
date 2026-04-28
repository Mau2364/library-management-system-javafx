package org.example.service;

import org.example.model.Prestamo;
import java.util.List;

public interface IPrestamoService {
    boolean prestarLibro(Prestamo prestamo);
    boolean devolverLibro(int idPrestamo);
    List<Prestamo> listar();
    boolean eliminarPrestamo(int idPrestamo);
}