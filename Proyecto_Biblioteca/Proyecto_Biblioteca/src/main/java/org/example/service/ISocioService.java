package org.example.service;

import org.example.model.Socio;

import java.util.List;

public interface ISocioService {
    boolean save(Socio socio);
    List<Socio> findAll();
    Socio findById(int id);
    boolean update(Socio socio);
    boolean delete(int id);
}