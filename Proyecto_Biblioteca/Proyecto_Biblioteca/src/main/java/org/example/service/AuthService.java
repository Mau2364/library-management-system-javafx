package org.example.service;

import org.example.model.Usuario;
import org.mindrot.jbcrypt.BCrypt;

public class AuthService {

    private final IUsuarioService usuarioService;

    public AuthService(IUsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }



    public boolean registrarUsuario(Usuario usuario) {
        if (usuario == null) {
            System.out.println("Usuario nulo");
            return false;
        }

        if (usuario.getPassword() == null || usuario.getPassword().isBlank()) {
            System.out.println("La contraseña es obligatoria");
            return false;
        }

        String passwordPlano = usuario.getPassword();
        String hash = BCrypt.hashpw(passwordPlano, BCrypt.gensalt());
        usuario.setPassword(hash);

        return usuarioService.save(usuario);
    }

    public Usuario login(String username, String passwordPlano) {
        if (username == null || username.isBlank()) {
            System.out.println("Usuario inválido");
            return null;
        }

        if (passwordPlano == null || passwordPlano.isBlank()) {
            System.out.println("Contraseña inválida");
            return null;
        }

        Usuario usuario = usuarioService.findByUsuario(username);

        if (usuario == null) {
            System.out.println("Usuario no encontrado");
            return null;
        }

        try {
            if (BCrypt.checkpw(passwordPlano, usuario.getPassword())) {
                return usuario;
            }
        } catch (IllegalArgumentException e) {
            if (passwordPlano.equals(usuario.getPassword())) {
                return usuario;
            }
        }

        System.out.println("Contraseña incorrecta");
        return null;
    }
}