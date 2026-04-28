package org.example.controller;

import org.example.model.*;
import org.example.service.*;
import org.example.view.Vista;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Controller {

    private Vista vista;
    private LibroService libroService;
    private SocioService socioService;
    private PrestamoService prestamoService;
    private UsuarioService usuarioService;
    private AuthService authService;
    private ReporteService reporteService;

    private Usuario usuarioLogueado;

    public Controller(Vista vista,
                      LibroService libroService,
                      SocioService socioService,
                      PrestamoService prestamoService,
                      UsuarioService usuarioService,
                      AuthService authService,
                      ReporteService reporteService) {

        this.vista = vista;
        this.libroService = libroService;
        this.socioService = socioService;
        this.prestamoService = prestamoService;
        this.usuarioService = usuarioService;
        this.authService = authService;
        this.reporteService = reporteService;
    }

    private int leerEntero(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Ingrese un número válido:");
            sc.next();
        }
        return sc.nextInt();
    }

    public void iniciar() {
        Scanner sc = vista.getScanner();
        int opcionInicio;

        do {
            System.out.println("\n===== BIENVENIDO =====");
            System.out.println("1. Iniciar sesión");
            System.out.println("2. Registrarse");
            System.out.println("0. Salir");
            System.out.print("Seleccione: ");
            opcionInicio = leerEntero(sc);
            sc.nextLine();

            switch (opcionInicio) {
                case 1 -> {
                    if (login()) menuPrincipal();
                }
                case 2 -> registrarUsuario();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }

        } while (opcionInicio != 0);
    }

    private boolean login() {
        Scanner sc = vista.getScanner();

        System.out.println("\n===== LOGIN =====");

        System.out.print("Usuario: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        usuarioLogueado = authService.login(username, password);

        if (usuarioLogueado != null) {
            System.out.println("Bienvenido " + usuarioLogueado.getUsuario() +
                    " | Rol: " + usuarioLogueado.getRol());
            return true;
        }

        System.out.println("Credenciales incorrectas");
        return false;
    }

    private void registrarUsuario() {
        Scanner sc = vista.getScanner();

        System.out.println("\n===== REGISTRO =====");

        System.out.print("Usuario: ");
        String username = sc.nextLine();

        System.out.print("Nombre completo: ");
        String nombre = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        System.out.print("Rol (admin / bibliotecario): ");
        String rol = sc.nextLine();

        if (!rol.equalsIgnoreCase("admin") && !rol.equalsIgnoreCase("bibliotecario")) {
            System.out.println("Rol inválido");
            return;
        }

        Usuario u = new Usuario();
        u.setUsuario(username);
        u.setNombreCompleto(nombre);
        u.setPassword(password);
        u.setRol(rol);

        if (authService.registrarUsuario(u)) {
            System.out.println("Usuario registrado correctamente");
        } else {
            System.out.println("Error al registrar usuario");
        }
    }

    private boolean esAdmin() {
        return usuarioLogueado != null &&
                usuarioLogueado.getRol().equalsIgnoreCase("admin");
    }

    private int mostrarMenuPorRol() {
        Scanner sc = vista.getScanner();

        System.out.println("\n====================================");
        System.out.println("   SISTEMA DE GESTIÓN DE BIBLIOTECA");
        System.out.println("====================================");

        System.out.println("Usuario: " + usuarioLogueado.getUsuario() +
                " | Rol: " + usuarioLogueado.getRol());

        System.out.println("1. Gestión de Libros");
        System.out.println("2. Préstamos y Devoluciones");

        if (esAdmin()) {
            System.out.println("3. Gestión de Socios");
            System.out.println("4. Gestión de Usuarios");
            System.out.println("5. Reportes");
        }

        System.out.println("0. Salir");
        System.out.print("Seleccione: ");

        return leerEntero(sc);
    }

    private void menuPrincipal() {
        int opcion;

        do {
            opcion = mostrarMenuPorRol();

            switch (opcion) {

                case 1 -> menuLibros();
                case 2 -> menuPrestamos();

                case 3 -> {
                    if (esAdmin()) menuSocios();
                    else System.out.println("Opción inválida");
                }

                case 4 -> {
                    if (esAdmin()) menuUsuarios();
                    else System.out.println("Opción inválida");
                }

                case 5 -> {
                    if (esAdmin()) menuReportes();
                    else System.out.println("Opción inválida");
                }

                case 0 -> System.out.println("Cerrando sesión...");
                default -> System.out.println("Opción inválida");
            }

        } while (opcion != 0);
    }

    private void menuLibros() {
        Scanner sc = vista.getScanner();
        int op;

        do {
            op = vista.subMenu("LIBROS");

            switch (op) {
                case 1:
                    sc.nextLine();
                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine();
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();
                    System.out.print("Autor: ");
                    String autor = sc.nextLine();
                    System.out.print("Editorial: ");
                    String editorial = sc.nextLine();
                    System.out.print("Año: ");
                    int anio = leerEntero(sc);
                    System.out.print("Ejemplares: ");
                    int ejemplares = leerEntero(sc);
                    System.out.print("Disponibles: ");
                    int disponibles = leerEntero(sc);

                    Libro libro = new Libro(isbn, titulo, autor, editorial, anio, ejemplares, disponibles);

                    System.out.println(libroService.save(libro) ? "Libro creado" : "Error al crear libro");
                    break;

                case 2: libroService.findAll().forEach(System.out::println);
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("ISBN: ");
                    Libro l = libroService.findById(sc.nextLine());
                    System.out.println(l != null ? l : "Libro no encontrado");
                    break;

                case 4:
                    System.out.print("ISBN: ");
                    System.out.println(libroService.delete(sc.next()) ? "Eliminado" : "No encontrado");
                    break;
            }

        } while (op != 0);
    }

    private void menuSocios() {
        Scanner sc = vista.getScanner();
        int op;

        do {
            op = vista.subMenu("SOCIOS");

            switch (op) {
                case 1:
                    if (!esAdmin()) {
                        System.out.println("Solo admin puede registrar socios");
                        break;
                    }

                    sc.nextLine();
                    Socio socio = new Socio();

                    System.out.print("Nombre: ");
                    socio.setNombre(sc.nextLine());

                    System.out.print("Email: ");
                    socio.setEmail(sc.nextLine());

                    System.out.print("Teléfono: ");
                    socio.setTelefono(sc.nextLine());

                    System.out.print("Dirección: ");
                    socio.setDireccion(sc.nextLine());

                    socio.setEstado("Activo");
                    socio.setFechaRegistro(LocalDate.now());

                    System.out.println(socioService.save(socio) ? "Creado" : "Error");
                    break;

                case 2: socioService.findAll().forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("ID: ");
                    System.out.println(socioService.findById(leerEntero(sc)));
                    break;

                case 4:
                    if (!esAdmin()) {
                        System.out.println("Solo admin puede eliminar socios");
                        break;
                    }

                    System.out.print("ID: ");
                    System.out.println(socioService.delete(leerEntero(sc)) ? "Eliminado" : "No encontrado");
                    break;
            }

        } while (op != 0);
    }

    private void menuPrestamos() {
        Scanner sc = vista.getScanner();
        int op;

        do {
            op = vista.subMenu("PRESTAMOS");

            switch (op) {
                case 1:
                    System.out.print("ID Socio: ");
                    int socioId = leerEntero(sc);

                    System.out.print("ISBN Libro: ");
                    String isbn = sc.next();

                    Prestamo p = new Prestamo();
                    Socio s = new Socio();
                    s.setId(socioId);

                    Libro lib = new Libro();
                    lib.setIsbn(isbn);

                    p.setSocio(s);
                    p.setLibro(lib);

                    System.out.println(prestamoService.prestarLibro(p) ?
                            "Préstamo creado" : "Error");
                    break;

                case 2:
                    List<Prestamo> prestamos = prestamoService.listar();

                    if (prestamos.isEmpty()) {
                        System.out.println("No hay préstamos registrados");
                    } else {
                        prestamos.forEach(System.out::println);
                    }

                    break;
                case 3:
                    System.out.print("ID del prestamo: ");
                    prestamoService.devolverLibro(leerEntero(sc));
                    break;

                case 4:
                    System.out.print("ID del prestamo: ");
                    prestamoService.eliminarPrestamo(leerEntero(sc));
                    break;
                case 5:

            }

        } while (op != 0);
    }


    private void menuUsuarios() {
        Scanner sc = vista.getScanner();
        int op;

        do {
            op = vista.subMenu("USUARIOS");

            switch (op) {
                case 1: registrarUsuario();
                    break;
                case 2: usuarioService.findAll().forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("ID: ");
                    System.out.println(usuarioService.findById(leerEntero(sc)));
                    break;
                case 4:
                    System.out.print("ID: ");
                    usuarioService.delete(leerEntero(sc));
                    break;
            }

        } while (op != 0);
    }


    private void menuReportes() {
        Scanner sc = vista.getScanner();
        int op;

        do {
            System.out.println("\n===== REPORTES =====");
            System.out.println("1. Libros prestados");
            System.out.println("2. Historial socio");
            System.out.println("0. Volver");
            System.out.print("Seleccione: ");

            op = leerEntero(sc);

            switch (op) {
                case 1 -> reporteService.librosPrestadosActualmente().forEach(System.out::println);
                case 2 -> {
                    System.out.print("ID socio: ");
                    reporteService.historialDeSocio(leerEntero(sc)).forEach(System.out::println);
                }
            }

        } while (op != 0);
    }
}

