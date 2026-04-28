package org.example.service;

import org.example.model.Usuario;
import java.util.List;

public interface IUsuarioService {
    boolean save(Usuario usuario);
    List<Usuario> findAll();
    Usuario findById(int id);
    Usuario findByUsuario(String usuario);
    boolean update(Usuario usuario);
    boolean delete(int id);
}