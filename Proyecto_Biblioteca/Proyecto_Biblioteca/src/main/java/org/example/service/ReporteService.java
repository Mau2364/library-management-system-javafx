package org.example.service;


import org.example.model.Libro;
import org.example.model.Prestamo;
import org.example.model.Socio;
import org.example.repository.ILibroRepository;
import org.example.repository.IPrestamoRepository;
import org.example.repository.SocioRepository;

import java.util.List;

public class ReporteService implements IReporteService {

    private final IPrestamoRepository prestamoRepository;
    private final ILibroRepository libroRepository;
    private final SocioRepository socioRepository;

    public ReporteService(IPrestamoRepository prestamoRepository,
                          ILibroRepository libroRepository,
                          SocioRepository socioRepository) {
        this.prestamoRepository = prestamoRepository;
        this.libroRepository = libroRepository;
        this.socioRepository = socioRepository;
    }

    @Override
    public List<Prestamo> librosPrestadosActualmente() {
        List<Prestamo> prestamos = prestamoRepository.findPrestamosActivos();
        completarDatos(prestamos);
        return prestamos;
    }

    @Override
    public List<Prestamo> historialDeSocio(int socioId) {
        if (socioId <= 0) {
            System.out.println("ID de socio inválido");
            return List.of();
        }

        List<Prestamo> prestamos = prestamoRepository.findHistorialBySocioId(socioId);
        completarDatos(prestamos);
        return prestamos;
    }

    private void completarDatos(List<Prestamo> prestamos) {
        for (Prestamo p : prestamos) {
            if (p.getLibro() != null && p.getLibro().getIsbn() != null) {
                Libro libroCompleto = libroRepository.findById(p.getLibro().getIsbn());
                p.setLibro(libroCompleto);
            }

            if (p.getSocio() != null && p.getSocio().getId() > 0) {
                Socio socioCompleto = socioRepository.findById(p.getSocio().getId());
                p.setSocio(socioCompleto);
            }
        }
    }
}