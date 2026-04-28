package org.example.service;

import org.example.model.Libro;
import org.example.model.Prestamo;
import org.example.model.Socio;
import org.example.repository.ILibroRepository;
import org.example.repository.IPrestamoRepository;
import org.example.repository.SocioRepository;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class PrestamoService implements IPrestamoService {

    private final IPrestamoRepository prestamoRepository;
    private final ILibroRepository libroRepository;
    private final SocioRepository socioRepository;

    public PrestamoService(IPrestamoRepository prestamoRepository, ILibroRepository libroRepository, SocioRepository socioRepository) {
        this.prestamoRepository = prestamoRepository;
        this.libroRepository = libroRepository;
        this.socioRepository = socioRepository;
    }

    @Override
    public boolean prestarLibro(Prestamo prestamo) {

        if (prestamo == null) {
            System.out.println("El préstamo es nulo");
            return false;
        }

        if (prestamo.getLibro() == null || prestamo.getLibro().getIsbn() == null || prestamo.getLibro().getIsbn().isBlank()) {
            System.out.println("Debe indicar un libro válido");
            return false;
        }

        if (prestamo.getSocio() == null || prestamo.getSocio().getId() <= 0) {
            System.out.println("Debe indicar un socio válido");
            return false;
        }

        String isbn = prestamo.getLibro().getIsbn();
        Libro libro = libroRepository.findById(isbn);

        if (libro == null) {
            System.out.println("Libro no encontrado");
            return false;
        }

        if (libro.getDisponibles() <= 0) {
            System.out.println("No hay libros disponibles");
            return false;
        }

        int socioId = prestamo.getSocio().getId();
        Socio socio = socioRepository.findById(socioId);

        if (socio == null) {
            System.out.println("Socio no encontrado");
            return false;
        }

        if (socio.getEstado() != null && !socio.getEstado().equalsIgnoreCase("Activo")) {
            System.out.println("El socio no está activo y no puede realizar préstamos");
            return false;
        }

        prestamo.setSocio(socio);
        prestamo.setLibro(libro);
        prestamo.setFecha_prestamo(LocalDate.now());
        prestamo.setFecha_limite(LocalDate.now().plusDays(7));
        prestamo.setFecha_devolucion(null);

        libro.setDisponibles(libro.getDisponibles() - 1);
        boolean libroActualizado = libroRepository.update(libro);

        if (!libroActualizado) {
            System.out.println("No se pudo actualizar la disponibilidad del libro");
            return false;
        }

        boolean guardado = prestamoRepository.save(prestamo);

        if (guardado) {
            System.out.println("Préstamo registrado correctamente");
            return true;
        } else {
            libro.setDisponibles(libro.getDisponibles() + 1);
            libroRepository.update(libro);
            System.out.println("No se pudo registrar el préstamo");
            return false;
        }
    }

    @Override
    public boolean devolverLibro(int idPrestamo) {

        if (idPrestamo <= 0) {
            System.out.println("ID de préstamo inválido");
            return false;
        }

        Prestamo prestamo = prestamoRepository.findById(idPrestamo);

        if (prestamo == null) {
            System.out.println("Préstamo no encontrado");
            return false;
        }

        if (prestamo.getFecha_devolucion() != null) {
            System.out.println("Este préstamo ya fue devuelto");
            return false;
        }

        if (prestamo.getLibro() == null || prestamo.getLibro().getIsbn() == null) {
            System.out.println("El préstamo no tiene un libro válido asociado");
            return false;
        }

        String isbn = prestamo.getLibro().getIsbn();
        Libro libro = libroRepository.findById(isbn);

        if (libro == null) {
            System.out.println("Libro no encontrado");
            return false;
        }

        LocalDate hoy = LocalDate.now();
        prestamo.setFecha_devolucion(hoy);

        if (prestamo.getFecha_limite() != null && hoy.isAfter(prestamo.getFecha_limite())) {
            long dias = ChronoUnit.DAYS.between(prestamo.getFecha_limite(), hoy);
            System.out.println("Devolución con retraso de " + dias + " día(s)");
        } else {
            System.out.println("Devolución realizada a tiempo");
        }

        libro.setDisponibles(libro.getDisponibles() + 1);
        boolean libroActualizado = libroRepository.update(libro);

        if (!libroActualizado) {
            System.out.println("No se pudo actualizar la disponibilidad del libro");
            return false;
        }

        boolean actualizado = prestamoRepository.update(prestamo);

        if (actualizado) {
            System.out.println("Préstamo actualizado correctamente");
            return true;
        } else {
            libro.setDisponibles(libro.getDisponibles() - 1);
            libroRepository.update(libro);
            System.out.println("No se pudo registrar la devolución");
            return false;
        }
    }

    @Override
    public List<Prestamo> listar() {

        List<Prestamo> prestamos = prestamoRepository.findAll();

        for (Prestamo p : prestamos) {

            if (p.getLibro() != null && p.getLibro().getIsbn() != null) {
                String isbn = p.getLibro().getIsbn();
                Libro libroCompleto = libroRepository.findById(isbn);
                p.setLibro(libroCompleto);
            }

            if (p.getSocio() != null && p.getSocio().getId() > 0) {
                int socioId = p.getSocio().getId();
                Socio socioCompleto = socioRepository.findById(socioId);
                p.setSocio(socioCompleto);
            }
        }

        return prestamos;
    }

    @Override
    public boolean eliminarPrestamo(int id) {

        if (id <= 0) {
            System.out.println("ID de préstamo inválido");
            return false;
        }

        Prestamo prestamo = prestamoRepository.findById(id);

        if (prestamo == null) {
            System.out.println("Préstamo no encontrado");
            return false;
        }

        if (prestamo.getLibro() == null || prestamo.getLibro().getIsbn() == null) {
            System.out.println("El préstamo no tiene un libro válido asociado");
            return false;
        }

        String isbn = prestamo.getLibro().getIsbn();
        Libro libro = libroRepository.findById(isbn);

        if (libro == null) {
            System.out.println("Libro no encontrado");
            return false;
        }

        if (prestamo.getFecha_devolucion() == null) {
            libro.setDisponibles(libro.getDisponibles() + 1);
            boolean libroActualizado = libroRepository.update(libro);

            if (!libroActualizado) {
                System.out.println("No se pudo restaurar la disponibilidad del libro");
                return false;
            }
        }

        boolean eliminado = prestamoRepository.delete(id);

        if (eliminado) {
            System.out.println("Préstamo eliminado correctamente");
            return true;
        } else {
            System.out.println("No se pudo eliminar el préstamo");
            return false;
        }
    }
}