package org.example;

import org.example.conexion.Conexion;
import org.example.controller.Controller;
import org.example.model.Usuario;
import org.example.repository.LibroRepository;
import org.example.repository.PrestamoRepository;
import org.example.repository.SocioRepository;
import org.example.repository.UsuarioRepository;
import org.example.service.AuthService;
import org.example.service.LibroService;
import org.example.service.PrestamoService;
import org.example.service.ReporteService;
import org.example.service.SocioService;
import org.example.service.UsuarioService;
import org.example.view.Vista;

import java.sql.Connection;

public class Main {
    public static void main(String[] args) {

        Connection conexion = Conexion.getConexion();

        if (conexion == null) {
            System.out.println("No se pudo establecer conexión con la base de datos");
            return;
        }

        LibroRepository libroRepo = new LibroRepository();
        SocioRepository socioRepo = new SocioRepository();
        PrestamoRepository prestamoRepo = new PrestamoRepository();
        UsuarioRepository usuarioRepo = new UsuarioRepository();

        LibroService libroService = new LibroService(libroRepo);
        SocioService socioService = new SocioService(socioRepo);
        UsuarioService usuarioService = new UsuarioService(usuarioRepo);
        PrestamoService prestamoService = new PrestamoService(prestamoRepo, libroRepo, socioRepo);
        AuthService authService = new AuthService(usuarioService);
        ReporteService reporteService = new ReporteService(prestamoRepo, libroRepo, socioRepo);

        if (usuarioService.findByUsuario("admin") == null) {
            Usuario admin = new Usuario();
            admin.setUsuario("admin");
            admin.setNombreCompleto("Administrador");
            admin.setPassword("admin123");
            admin.setRol("admin");

            if (authService.registrarUsuario(admin)) {
                System.out.println("Usuario admin creado correctamente");
            } else {
                System.out.println("No se pudo crear el usuario admin");
            }
        }

        Vista vista = new Vista();

        Controller controller = new Controller(
                vista,
                libroService,
                socioService,
                prestamoService,
                usuarioService,
                authService,
                reporteService
        );

        controller.iniciar();
    }
}