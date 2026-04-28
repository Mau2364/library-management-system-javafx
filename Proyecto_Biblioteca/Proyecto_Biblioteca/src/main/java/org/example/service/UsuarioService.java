package org.example.service;

import org.example.model.Usuario;
import org.example.repository.IUsuarioRepository;

import java.util.List;

public class UsuarioService implements IUsuarioService {

    private final IUsuarioRepository repository;

    public UsuarioService(IUsuarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean save(Usuario usuario) {
        if (usuario == null) {
            System.out.println("Usuario nulo");
            return false;
        }

        if (usuario.getUsuario() == null || usuario.getUsuario().isBlank()) {
            System.out.println("Usuario inválido");
            return false;
        }

        if (usuario.getPassword() == null || usuario.getPassword().isBlank()) {
            System.out.println("Password inválido");
            return false;
        }

        if (usuario.getRol() == null || usuario.getRol().isBlank()) {
            System.out.println("Rol inválido");
            return false;
        }

        Usuario existente = repository.findByUsuario(usuario.getUsuario());
        if (existente != null) {
            System.out.println("Ya existe un usuario con ese nombre");
            return false;
        }

        return repository.save(usuario);
    }

    @Override
    public List<Usuario> findAll() {
        return repository.findAll();
    }

    @Override
    public Usuario findById(int id) {
        if (id <= 0) {
            System.out.println("ID inválido");
            return null;
        }
        return repository.findById(id);
    }

    @Override
    public Usuario findByUsuario(String usuario) {
        if (usuario == null || usuario.isBlank()) {
            System.out.println("Usuario inválido");
            return null;
        }
        return repository.findByUsuario(usuario);
    }

    @Override
    public boolean update(Usuario usuario) {
        if (usuario == null) {
            System.out.println("Usuario nulo");
            return false;
        }

        if (usuario.getId() <= 0) {
            System.out.println("ID inválido");
            return false;
        }

        if (usuario.getUsuario() == null || usuario.getUsuario().isBlank()) {
            System.out.println("Usuario inválido");
            return false;
        }

        if (usuario.getPassword() == null || usuario.getPassword().isBlank()) {
            System.out.println("Password inválido");
            return false;
        }

        if (usuario.getRol() == null || usuario.getRol().isBlank()) {
            System.out.println("Rol inválido");
            return false;
        }

        return repository.update(usuario);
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