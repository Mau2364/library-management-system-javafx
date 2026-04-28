package org.example.service;

import org.example.model.Socio;
import org.example.repository.SocioRepository;

import java.util.List;

public class SocioService implements ISocioService {

    private final SocioRepository repository;

    public SocioService(SocioRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean save(Socio socio) {
        if (socio == null) {
            System.out.println("Socio nulo");
            return false;
        }

        if (socio.getNombre() == null || socio.getNombre().isBlank()) {
            System.out.println("Nombre inválido");
            return false;
        }

        if (socio.getEmail() == null || socio.getEmail().isBlank()) {
            System.out.println("Email inválido");
            return false;
        }

        return repository.save(socio);
    }

    @Override
    public List<Socio> findAll() {
        return repository.findAll();
    }

    @Override
    public Socio findById(int id) {
        if (id <= 0) {
            System.out.println("ID inválido");
            return null;
        }
        return repository.findById(id);
    }

    @Override
    public boolean update(Socio socio) {
        if (socio == null) {
            System.out.println("Socio nulo");
            return false;
        }

        if (socio.getId() <= 0) {
            System.out.println("ID inválido");
            return false;
        }

        if (socio.getNombre() == null || socio.getNombre().isBlank()) {
            System.out.println("Nombre inválido");
            return false;
        }

        if (socio.getEmail() == null || socio.getEmail().isBlank()) {
            System.out.println("Email inválido");
            return false;
        }

        if (socio.getEstado() == null || socio.getEstado().isBlank()) {
            System.out.println("Estado inválido");
            return false;
        }

        return repository.update(socio);
    }

    @Override
    public boolean delete(int id) {
        if (id <= 0) {
            System.out.println("ID inválido");
            return false;
        }
        return repository.delete(id);
    }
}