package org.example.fx.controllerfx;

import javafx.fxml.FXML;
import org.example.repository.LibroRepository;
import org.example.repository.PrestamoRepository;
import org.example.repository.SocioRepository;
import org.example.service.LibroService;
import org.example.service.PrestamoService;
import org.example.service.SocioService;

import javafx.scene.control.Label;

public class DashboardController {
    @FXML
    private Label lblLibros;
    @FXML private Label lblSocios;
    @FXML private Label lblPrestamos;

    public void initialize() {

        LibroService libroService = new LibroService(new LibroRepository());
        SocioService socioService = new SocioService(new SocioRepository());
        PrestamoService prestamoService = new PrestamoService(
                new PrestamoRepository(),
                new LibroRepository(),
                new SocioRepository()
        );

        lblLibros.setText("Libros: " + libroService.findAll().size());
        lblSocios.setText("Socios: " + socioService.findAll().size());
        lblPrestamos.setText("Préstamos: " + prestamoService.listar().size());
    }
}
