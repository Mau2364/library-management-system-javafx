package org.example.fx.controllerfx;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import javafx.scene.control.cell.PropertyValueFactory;

import org.example.fx.util.Session;
import org.example.model.Libro;
import org.example.model.Usuario;
import org.example.repository.LibroRepository;
import org.example.service.LibroService;

import java.util.List;

public class LibrosController {

    @FXML
    private TableView<Libro> tablaLibros;

    @FXML
    private TableColumn<Libro, String> colIsbn;

    @FXML
    private TableColumn<Libro, String> colTitulo;

    @FXML
    private TableColumn<Libro, String> colAutor;
    @FXML
    private TableColumn<Libro, Integer> colEjemplares;
    @FXML
    private TableColumn<Libro, Integer> colDisponibles;

    private LibroService libroService;

    Usuario usuario = Session.usuarioActual;

    public void initialize() {

        tablaLibros.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        colIsbn.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colAutor.setCellValueFactory(new PropertyValueFactory<>("autor"));
        colEjemplares.setCellValueFactory(new PropertyValueFactory<>("ejemplares"));
        colDisponibles.setCellValueFactory(new PropertyValueFactory<>("disponibles"));

        libroService = new LibroService(new LibroRepository());

        cargarLibros();
    }


    @FXML
    private void cargarLibros() {
        List<Libro> lista = libroService.findAll();
        System.out.println("Libros cargados: " + lista.size());
        if (lista.isEmpty()) {
            System.out.println("No hay libros");
        }
        tablaLibros.setItems(FXCollections.observableArrayList(lista));
    }

    @FXML
    private void volver(javafx.event.ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/menu.fxml")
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
    @FXML
    private void abrirFormulario(javafx.event.ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/agregar_libro.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = (Stage)
                    ((javafx.scene.Node) event.getSource())
                            .getScene()
                            .getWindow();

            stage.setScene(scene);
            stage.setMaximized(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void editarLibro(javafx.event.ActionEvent event) {
        try {
            Libro seleccionado = tablaLibros.getSelectionModel().getSelectedItem();

            if (seleccionado == null) {
                System.out.println("Seleccione un libro primero");
                return;
            }

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/agregar_libro.fxml")
            );

            Scene scene = new Scene(loader.load());

            AgregarLibroController controller = loader.getController();

            controller.setLibro(seleccionado);

            Stage stage = (Stage)
                    ((javafx.scene.Node) event.getSource())
                            .getScene()
                            .getWindow();

            stage.setScene(scene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void mostrarAlerta(String mensaje, String titulo, javafx.scene.control.Alert.AlertType tipo) {

        javafx.scene.control.Alert alerta = new javafx.scene.control.Alert(tipo);

        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);

        alerta.showAndWait();
    }
    @FXML
    private void eliminarLibro() {

        Libro seleccionado = tablaLibros.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAlerta("Debe seleccionar un libro", "Error", javafx.scene.control.Alert.AlertType.WARNING);
            return;
        }

        javafx.scene.control.Alert alerta = new javafx.scene.control.Alert(
                javafx.scene.control.Alert.AlertType.CONFIRMATION
        );

        alerta.setTitle("Confirmar eliminación");
        alerta.setHeaderText("¿Está seguro?");
        alerta.setContentText("Se eliminará el libro: " + seleccionado.getTitulo());

        java.util.Optional<javafx.scene.control.ButtonType> resultado = alerta.showAndWait();

        if (resultado.isPresent() && resultado.get() == javafx.scene.control.ButtonType.OK) {

            boolean eliminado = libroService.delete(seleccionado.getIsbn());

            if (eliminado) {
                mostrarAlerta("Libro eliminado correctamente", "Éxito", javafx.scene.control.Alert.AlertType.INFORMATION);
                cargarLibros();
            } else {
                mostrarAlerta("No se pudo eliminar", "Error", javafx.scene.control.Alert.AlertType.ERROR);
            }
        }
    }
}