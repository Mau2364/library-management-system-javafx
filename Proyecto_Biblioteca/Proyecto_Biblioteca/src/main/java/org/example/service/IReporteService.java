package org.example.service;

import org.example.model.Prestamo;

import java.util.List;

public interface IReporteService {
    List<Prestamo> librosPrestadosActualmente();
    List<Prestamo> historialDeSocio(int socioId);
}