package org.example.fx.controllerfx;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import org.example.model.Libro;
import org.example.repository.LibroRepository;
import org.example.service.LibroService;

public class AgregarLibroController {

    @FXML private TextField txtIsbn;
    @FXML private TextField txtTitulo;
    @FXML private TextField txtAutor;
    @FXML private TextField txtEditorial;
    @FXML private TextField txtAnio;
    @FXML private TextField txtEjemplares;
    @FXML private TextField txtDisponibles;
    @FXML private Label lblMensaje;

    private LibroService libroService;

    private Libro libroActual = null;
    public void initialize() {
        libroService = new LibroService(new LibroRepository());
    }

    @FXML
    private void guardarLibro() {
        try {

            Libro libro;

            if (libroActual == null) {
                libro = new Libro(
                        txtIsbn.getText(),
                        txtTitulo.getText(),
                        txtAutor.getText(),
                        txtEditorial.getText(),
                        Integer.parseInt(txtAnio.getText()),
                        Integer.parseInt(txtEjemplares.getText()),
                        Integer.parseInt(txtDisponibles.getText())
                );

                boolean guardado = libroService.save(libro);

                lblMensaje.setText(guardado ? "Libro creado" : "Error al crear");

            } else {

                libroActual.setTitulo(txtTitulo.getText());
                libroActual.setAutor(txtAutor.getText());
                libroActual.setEditorial(txtEditorial.getText());
                libroActual.setAnio(Integer.parseInt(txtAnio.getText()));
                libroActual.setEjemplares(Integer.parseInt(txtEjemplares.getText()));
                libroActual.setDisponibles(Integer.parseInt(txtDisponibles.getText()));

                boolean actualizado = libroService.update(libroActual);

                lblMensaje.setText(actualizado ? "Libro actualizado" : "Error al actualizar");
            }

        } catch (Exception e) {
            lblMensaje.setText("Datos inválidos");
        }
    }

    private void limpiarCampos() {
        txtIsbn.clear();
        txtTitulo.clear();
        txtAutor.clear();
        txtEditorial.clear();
        txtAnio.clear();
        txtEjemplares.clear();
        txtDisponibles.clear();
    }

    @FXML
    private void volver(javafx.event.ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/libros.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = (Stage)
                    ((javafx.scene.Node) event.getSource())
                            .getScene()
                            .getWindow();

            stage.setScene(scene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void setLibro(Libro libro) {
        this.libroActual = libro;

        txtIsbn.setText(libro.getIsbn());
        txtTitulo.setText(libro.getTitulo());
        txtAutor.setText(libro.getAutor());
        txtEditorial.setText(libro.getEditorial());
        txtAnio.setText(String.valueOf(libro.getAnio()));
        txtEjemplares.setText(String.valueOf(libro.getEjemplares()));
        txtDisponibles.setText(String.valueOf(libro.getDisponibles()));

        txtIsbn.setDisable(true);
    }
}
