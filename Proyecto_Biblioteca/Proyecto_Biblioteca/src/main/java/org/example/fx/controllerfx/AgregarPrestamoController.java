package org.example.fx.controllerfx;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.example.model.Libro;
import org.example.model.Prestamo;
import org.example.model.Socio;
import org.example.repository.LibroRepository;
import org.example.repository.PrestamoRepository;
import org.example.repository.SocioRepository;
import org.example.service.LibroService;
import org.example.service.PrestamoService;
import org.example.service.SocioService;

public class AgregarPrestamoController {

    @FXML private ComboBox<Socio> comboSocios;
    @FXML private ComboBox<Libro> comboLibros;

    @FXML private Label lblMensaje;
    private PrestamoService prestamoService;
    private SocioService socioService;
    private LibroService libroService;

    public void initialize() {

        prestamoService = new PrestamoService(
                new PrestamoRepository(),
                new LibroRepository(),
                new SocioRepository()
        );

        socioService = new SocioService(new SocioRepository());
        libroService = new LibroService(new LibroRepository());

        cargarDatos();
    }

    private void cargarDatos() {

        comboSocios.setItems(
                FXCollections.observableArrayList(
                        socioService.findAll()
                )
        );

        comboLibros.setItems(
                FXCollections.observableArrayList(
                        libroService.findAll()
                )
        );
    }


    @FXML
    private void guardar() {

        Socio socio = comboSocios.getValue();
        Libro libro = comboLibros.getValue();

        if (socio == null || libro == null) {
            lblMensaje.setText("Seleccione socio y libro");
            return;
        }

        Prestamo prestamo = new Prestamo();
        prestamo.setSocio(socio);
        prestamo.setLibro(libro);

        boolean resultado = prestamoService.prestarLibro(prestamo);

        if (resultado) {
            volver();
        } else {
            lblMensaje.setText("No hay libros disponibles");
        }
    }

    @FXML
    private void volver() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/prestamos.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) comboSocios.getScene().getWindow();
            stage.setScene(scene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}