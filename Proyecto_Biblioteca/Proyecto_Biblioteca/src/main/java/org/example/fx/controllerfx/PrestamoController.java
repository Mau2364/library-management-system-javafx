package org.example.fx.controllerfx;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.fx.util.Session;
import org.example.model.Prestamo;
import org.example.model.Usuario;
import org.example.repository.LibroRepository;
import org.example.repository.PrestamoRepository;
import org.example.repository.SocioRepository;
import org.example.service.PrestamoService;
import javafx.scene.paint.Color;
import javafx.scene.control.TableCell;
import java.time.LocalDate;

import java.util.List;

public class PrestamoController {

    @FXML private TableView<Prestamo> tablaPrestamos;
    @FXML private TableColumn<Prestamo, Integer> colId;
    @FXML private TableColumn<Prestamo, String> colSocio;
    @FXML private TableColumn<Prestamo, String> colLibro;
    @FXML private TableColumn<Prestamo, String> colFecha;
    @FXML private TableColumn<Prestamo, String> colDevolucion;
    @FXML private TableColumn<Prestamo, String> colEstado;

    private PrestamoService prestamoService;

    Usuario usuario = Session.usuarioActual;
    public void initialize() {

        tablaPrestamos.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        prestamoService = new PrestamoService(
                new PrestamoRepository(),
                new LibroRepository(),
                new SocioRepository()
        );

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        colSocio.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(
                        cell.getValue().getSocio() != null ?
                                cell.getValue().getSocio().getNombre() : ""
                )
        );

        colLibro.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(
                        cell.getValue().getLibro() != null ?
                                cell.getValue().getLibro().getTitulo() : ""
                )
        );

        colFecha.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(
                        cell.getValue().getFecha_prestamo() != null ?
                                cell.getValue().getFecha_prestamo().toString() : ""
                )
        );

        colDevolucion.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(
                        cell.getValue().getFecha_devolucion() != null ?
                                cell.getValue().getFecha_devolucion().toString() : "Pendiente"
                )
        );

        colEstado.setCellFactory(column -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);

                if (empty) {
                    setText(null);
                    setStyle("");
                    return;
                }

                Prestamo p = getTableView().getItems().get(getIndex());

                if (p.getFecha_devolucion() != null) {
                    setText("Devuelto");
                    setTextFill(Color.GRAY);

                } else if (p.getFecha_limite() != null &&
                        LocalDate.now().isAfter(p.getFecha_limite())) {

                    setText("Vencido");
                    setTextFill(Color.RED);

                } else {
                    setText("Activo");
                    setTextFill(Color.GREEN);
                }
            }
        });
        cargarPrestamos();
    }

    private void cargarPrestamos() {

        List<Prestamo> lista = prestamoService.listar();

        tablaPrestamos.setItems(
                FXCollections.observableArrayList(lista)
        );
    }

    @FXML
    private void devolverLibro() {

        Prestamo p = tablaPrestamos.getSelectionModel().getSelectedItem();

        if (p == null) {
            mostrarAlerta("Seleccione un préstamo");
            return;
        }

        prestamoService.devolverLibro(p.getId());
        cargarPrestamos();
    }

    @FXML
    private void eliminarPrestamo() {

        Prestamo p = tablaPrestamos.getSelectionModel().getSelectedItem();

        if (p == null) {
            mostrarAlerta("Seleccione un préstamo");
            return;
        }

        prestamoService.eliminarPrestamo(p.getId());
        cargarPrestamos();
    }

    @FXML
    private void prestarLibro() {
        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/agregar_prestamo.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) tablaPrestamos.getScene().getWindow();
            stage.setScene(scene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void mostrarAlerta(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setTitle("Aviso");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    @FXML
    private void volver() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/menu.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) tablaPrestamos.getScene().getWindow();
            stage.setScene(scene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}