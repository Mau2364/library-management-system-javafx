package org.example.fx.controllerfx;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.fx.util.SceneManager;
import org.example.model.Usuario;
import org.example.repository.UsuarioRepository;
import org.example.service.AuthService;
import org.example.service.UsuarioService;

public class RegistroController {

    @FXML private TextField txtUsuario;
    @FXML private TextField txtNombre;
    @FXML private PasswordField txtPassword;
    @FXML private ComboBox<String> cbRol;
    @FXML private Label lblMensaje;

    private AuthService authService;


    @FXML
    private void registrar() {

        String usuario = txtUsuario.getText().trim();
        String nombre = txtNombre.getText().trim();
        String password = txtPassword.getText().trim();
        String rol = cbRol.getValue();

        if (usuario.isEmpty() || nombre.isEmpty() || password.isEmpty() || rol == null) {
            lblMensaje.setText("Complete todos los campos");
            return;
        }

        Usuario u = new Usuario();
        u.setUsuario(usuario);
        u.setNombreCompleto(nombre);
        u.setPassword(password);
        u.setRol(rol);

        boolean registrado = authService.registrarUsuario(u);

        if (registrado) {
            lblMensaje.setText("Usuario registrado correctamente");
        } else {
            lblMensaje.setText("Error al registrar");
        }
    }

    public void setAuthService(AuthService authService) {
        this.authService = authService;
    }

    @FXML
    private void volver(javafx.event.ActionEvent event) {

        Stage stage = (Stage)
                ((javafx.scene.Node) event.getSource())
                        .getScene()
                        .getWindow();

        SceneManager.cambiarEscenaConAuth(stage, "/fxml/login.fxml", authService);
    }
}