package org.example.repository;

import org.example.model.Usuario;
import java.util.List;

public interface IUsuarioRepository {
    boolean save(Usuario usuario);
    List<Usuario> findAll();
    Usuario findById(int id);
    Usuario findByUsuario(String usuario);
    boolean update(Usuario usuario);
    boolean delete(int id);
}