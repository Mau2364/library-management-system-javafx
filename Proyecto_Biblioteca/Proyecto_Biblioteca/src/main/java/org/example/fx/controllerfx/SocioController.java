package org.example.fx.controllerfx;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.fx.util.Session;
import org.example.model.Socio;
import org.example.model.Usuario;
import org.example.repository.SocioRepository;
import org.example.service.SocioService;

import java.util.List;

public class SocioController {

    @FXML private TableView<Socio> tablaSocios;
    @FXML private TableColumn<Socio, Integer> colId;
    @FXML private TableColumn<Socio, String> colNombre;
    @FXML private TableColumn<Socio, String> colEmail;
    @FXML private TableColumn<Socio, String> colDireccion;
    @FXML private TableColumn<Socio, String> colEstado;

    private SocioService socioService;

    Usuario usuario = Session.usuarioActual;
    public void initialize() {

        tablaSocios.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colDireccion.setCellValueFactory(new PropertyValueFactory<>("direccion"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        socioService = new SocioService(new SocioRepository());

        cargarSocios();
    }

    @FXML
    private void cargarSocios() {

        List<Socio> lista = socioService.findAll();

        if (lista.isEmpty()) {
            System.out.println("No hay socios");
        }

        tablaSocios.setItems(
                FXCollections.observableArrayList(lista)
        );
    }

    @FXML
    private void abrirFormulario() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/agregar_socio.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) tablaSocios.getScene().getWindow();
            stage.setScene(scene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void editarSocio() {
        try {
            Socio seleccionado =
                    tablaSocios.getSelectionModel().getSelectedItem();

            if (seleccionado == null) {
                System.out.println("Seleccione un socio");
                return;
            }

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/agregar_socio.fxml")
            );

            Scene scene = new Scene(loader.load());

            AgregarSocioController controller = loader.getController();
            controller.setSocio(seleccionado);

            Stage stage = (Stage) tablaSocios.getScene().getWindow();
            stage.setScene(scene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void eliminarSocio() {

        Socio seleccionado =
                tablaSocios.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            System.out.println("Seleccione un socio");
            return;
        }

        boolean eliminado =
                socioService.delete(seleccionado.getId());

        if (eliminado) {
            cargarSocios();
        }
    }
    @FXML
    private void volver() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/menu.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) tablaSocios.getScene().getWindow();
            stage.setScene(scene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}