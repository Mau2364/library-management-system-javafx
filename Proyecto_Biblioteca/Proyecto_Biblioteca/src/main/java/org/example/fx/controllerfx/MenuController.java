package org.example.fx.controllerfx;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import org.example.fx.util.SceneManager;
import org.example.fx.util.Session;
import org.example.model.Usuario;

import org.example.service.AuthService;

public class MenuController {


    private AuthService authService;
    @FXML
    private Label lblBienvenida;

    @FXML
    private Label lblNombreusuario;
    @FXML
    private Label lblApellido;
    @FXML
    private Button btnUsuarios;
    @FXML
    private Button btnReportes;

    @FXML
    private Label lblUsuario;
    @FXML
    private Label lblRol;
    private Usuario usuario;


    public void initialize() {
        usuario = Session.usuarioActual;

        if (usuario != null) {
            lblUsuario.setText(usuario.getUsuario());
            lblRol.setText("Rol: " + usuario.getRol());
            aplicarPermisos();
        }
    }

    private void aplicarPermisos() {

        if (usuario.getRol().equalsIgnoreCase("bibliotecario")) {

            btnUsuarios.setVisible(false);
            btnReportes.setVisible(false);
        }

    }
    @FXML
    private AnchorPane root;
    private void cambiarVentana(String rutaFXML) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(rutaFXML)
            );

            Scene scene = new Scene(loader.load());

          //  Stage stage = (Stage) lblBienvenida.getScene().getWindow();
            Stage stage = (Stage) root.getScene().getWindow();

            double width = stage.getWidth();
            double height = stage.getHeight();

            stage.setScene(scene);

            stage.setWidth(width);
            stage.setHeight(height);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void abrirSocios() {
        cambiarVentana("/fxml/socios.fxml");
    }

    @FXML
    private void abrirLibros() {
        cambiarVentana("/fxml/libros.fxml");
    }

    @FXML
    private void abrirPrestamos() {
        cambiarVentana("/fxml/prestamos.fxml");
    }

    @FXML
    private void abrirUsuarios() {
        cambiarVentana("/fxml/usuarios.fxml");
    }

    @FXML
    private void abrirReportes() {
        cambiarVentana("/fxml/reportes.fxml");
    }
    public void setAuthService(AuthService authService) {
        this.authService = authService;
    }
    @FXML
    private void cerrarSesion() {
        Session.usuarioActual = null;

        Stage stage = (Stage) root.getScene().getWindow();
        SceneManager.cambiarEscenaConAuth(stage, "/fxml/login.fxml", authService);
    }
}
