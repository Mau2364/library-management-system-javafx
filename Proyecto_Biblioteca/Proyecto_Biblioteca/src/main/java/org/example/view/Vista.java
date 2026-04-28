package org.example.view;

import java.util.Scanner;

public class Vista {

    private final Scanner scanner;

    public Vista() {
        this.scanner = new Scanner(System.in);
    }

    public Scanner getScanner() {
        return scanner;
    }

    public int menuPrincipal() {
        System.out.println("\n====================================");
        System.out.println("   SISTEMA DE GESTIÓN DE BIBLIOTECA");
        System.out.println("====================================");
        System.out.println("1. Gestión de Libros");
        System.out.println("2. Gestión de Socios");
        System.out.println("3. Préstamos y Devoluciones");
        System.out.println("4. Gestión de Usuarios");
        System.out.println("5. Reportes");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
        return leerEntero();
    }

    public int subMenu(String titulo) {
        System.out.println("\n========== " + titulo + " ==========");

        switch (titulo.toUpperCase()) {
            case "LIBROS":
                System.out.println("1. Registrar libro");
                System.out.println("2. Listar libros");
                System.out.println("3. Buscar libro por ISBN");
                System.out.println("4. Eliminar libro");
                System.out.println("5. Editar libro");
                System.out.println("0. Volver");
                break;

            case "SOCIOS":
                System.out.println("1. Registrar socio");
                System.out.println("2. Listar socios");
                System.out.println("3. Buscar socio por ID");
                System.out.println("4. Eliminar socio");
                System.out.println("5. Editar socio");
                System.out.println("0. Volver");
                break;


            case "PRESTAMOS":
                System.out.println("1. Registrar préstamo");
                System.out.println("2. Listar préstamos");
                System.out.println("3. Devolver libro");
                System.out.println("4. Eliminar préstamo");

                System.out.println("0. Volver");
                break;

            case "USUARIOS":
                System.out.println("1. Registrar usuario");
                System.out.println("2. Listar usuarios");
                System.out.println("3. Buscar usuario por ID");
                System.out.println("4. Eliminar usuario");
                System.out.println("5. Editar usuario");
                System.out.println("0. Volver");
                break;

            default:
                System.out.println("1. Opción 1");
                System.out.println("2. Opción 2");
                System.out.println("3. Opción 3");
                System.out.println("4. Opción 4");
                System.out.println("5. opcion 5");
                System.out.println("0. Volver");
                break;
        }

        System.out.print("Seleccione una opción: ");
        return leerEntero();
    }

    private int leerEntero() {
        while (!scanner.hasNextInt()) {
            System.out.print("Ingrese un número válido: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}