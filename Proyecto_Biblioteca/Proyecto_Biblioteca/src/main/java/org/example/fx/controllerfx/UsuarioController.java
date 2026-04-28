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
import org.example.model.Usuario;
import org.example.repository.UsuarioRepository;
import org.example.service.UsuarioService;

public class UsuarioController {

    @FXML private TableView<Usuario> tablaUsuarios;
    @FXML private TableColumn<Usuario, Integer> colId;
    @FXML private TableColumn<Usuario, String> colUsuario;
    @FXML private TableColumn<Usuario, String> colNombre;
    @FXML private TableColumn<Usuario, String> colRol;

    private UsuarioService usuarioService;

    Usuario usuario = Session.usuarioActual;
    public void initialize() {
        usuarioService = new UsuarioService(new UsuarioRepository());

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colUsuario.setCellValueFactory(new PropertyValueFactory<>("usuario"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombreCompleto"));
        colRol.setCellValueFactory(new PropertyValueFactory<>("rol"));

        cargarUsuarios();
    }

    @FXML
    private void cargarUsuarios() {
        tablaUsuarios.setItems(
                FXCollections.observableArrayList(usuarioService.findAll())
        );
    }

    @FXML
    private void abrirFormulario() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/agregar_usuario.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage =
                    (Stage) tablaUsuarios.getScene().getWindow();

            stage.setScene(scene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void editarUsuario() {
        try {
            Usuario seleccionado =
                    tablaUsuarios.getSelectionModel().getSelectedItem();

            if (seleccionado == null) {
                System.out.println("Seleccione un usuario");
                return;
            }

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/agregar_usuario.fxml")
            );

            Scene scene = new Scene(loader.load());

            agregarUsuarioController controller =
                    loader.getController();

            controller.setUsuario(seleccionado);

            Stage stage =
                    (Stage) tablaUsuarios.getScene().getWindow();

            stage.setScene(scene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void eliminarUsuario() {

        Usuario seleccionado =
                tablaUsuarios.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            System.out.println("Seleccione un usuario");
            return;
        }

        usuarioService.delete(seleccionado.getId());
        cargarUsuarios();
    }

    @FXML
    private void volver() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/menu.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage =
                    (Stage) tablaUsuarios.getScene().getWindow();

            stage.setScene(scene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}