package org.example.model;

import java.time.LocalDate;

public class Prestamo {
    private int id;
    private Socio socio;
    private Libro libro;
    private LocalDate fecha_prestamo;
    private LocalDate fecha_devolucion;
    private LocalDate fecha_limite;

    public Prestamo() {
    }

    public Prestamo(int id, Socio socio, Libro libro, LocalDate fecha_prestamo, LocalDate fecha_devolucion, LocalDate fecha_limite) {
        this.id = id;
        this.socio = socio;
        this.libro = libro;
        this.fecha_prestamo = fecha_prestamo;
        this.fecha_devolucion = fecha_devolucion;
        this.fecha_limite = fecha_limite;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Socio getSocio() {
        return socio;
    }

    public void setSocio(Socio socio) {
        this.socio = socio;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public LocalDate getFecha_prestamo() {
        return fecha_prestamo;
    }

    public void setFecha_prestamo(LocalDate fecha_prestamo) {
        this.fecha_prestamo = fecha_prestamo;
    }

    public LocalDate getFecha_devolucion() {
        return fecha_devolucion;
    }

    public void setFecha_devolucion(LocalDate fecha_devolucion) {
        this.fecha_devolucion = fecha_devolucion;
    }

    public LocalDate getFecha_limite() {
        return fecha_limite;
    }

    public void setFecha_limite(LocalDate fecha_limite) {
        this.fecha_limite = fecha_limite;
    }

    @Override
    public String toString() {
        return "Prestamo{" +
                "id=" + id +
                ", socio=" + (socio != null ? socio.getNombre() : "null") +
                ", libro=" + (libro != null ? libro.getTitulo() : "null") +
                ", fecha_prestamo=" + fecha_prestamo +
                ", fecha_devolucion=" + fecha_devolucion +
                ", fecha_limite=" + fecha_limite +
                '}';
    }
}