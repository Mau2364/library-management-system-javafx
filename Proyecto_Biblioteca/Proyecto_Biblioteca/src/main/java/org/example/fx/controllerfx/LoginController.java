package org.example.fx.controllerfx;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import org.example.fx.util.SceneManager;
import org.example.fx.util.Session;
import org.example.model.Usuario;
import org.example.service.AuthService;

public class LoginController {

    @FXML
    private AnchorPane root;
    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblMensaje;

    private AuthService authService;


    public void setAuthService(AuthService authService) {
        this.authService = authService;
    }

    @FXML
    private void login() {

        String username = txtUsuario.getText().trim();
        String password = txtPassword.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            lblMensaje.setText("Complete todos los campos");
            return;
        }

        Usuario usuario = authService.login(username, password);

        if (usuario != null) {
            System.out.println("Login correcto");
            Session.usuarioActual = usuario;

            abrirMenu(usuario);
        } else {
            lblMensaje.setText("Credenciales incorrectas");
        }
    }

    @FXML
    private void minimizar() {
        Stage stage = (Stage) root.getScene().getWindow();
        stage.setIconified(true);
    }

    @FXML
    private void maximizar() {
        Stage stage = (Stage) root.getScene().getWindow();
        stage.setMaximized(!stage.isMaximized());
    }

    @FXML
    private void cerrar() {
        Stage stage = (Stage) root.getScene().getWindow();
        stage.close();
    }

    @FXML
    private void irRegistro(javafx.event.ActionEvent event) {

        Stage stage = (Stage)
                ((javafx.scene.Node) event.getSource())
                        .getScene()
                        .getWindow();

        SceneManager.cambiarEscenaConAuth(stage, "/fxml/registro.fxml", authService);
    }

    private void abrirMenu(Usuario usuario) {
        try {
            System.out.println("Abriendo menú...");

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/menu.fxml")
            );

            Scene scene = new Scene(loader.load());

            MenuController controller = loader.getController();

            controller.setAuthService(authService);

            Stage stage = new Stage();
            stage.setTitle("Sistema Biblioteca");
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.show();

            Stage actual = (Stage) txtUsuario.getScene().getWindow();
            actual.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}