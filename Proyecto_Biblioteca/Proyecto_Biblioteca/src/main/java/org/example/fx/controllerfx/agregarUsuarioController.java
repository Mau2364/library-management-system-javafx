package org.example.fx.controllerfx;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.model.Usuario;
import org.example.repository.UsuarioRepository;
import org.example.service.UsuarioService;

public class agregarUsuarioController {

    @FXML private TextField txtUsuario;
    @FXML private TextField txtNombre;
    @FXML private TextField txtPassword;
    @FXML private TextField txtRol;

    private UsuarioService usuarioService;
    private Usuario usuario;

    public void initialize() {
        usuarioService = new UsuarioService(new UsuarioRepository());
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;

        txtUsuario.setText(usuario.getUsuario());
        txtNombre.setText(usuario.getNombreCompleto());
        txtPassword.setText(usuario.getPassword());
        txtRol.setText(usuario.getRol());
    }

    @FXML
    private void guardar() {

        if (usuario == null) {
            usuario = new Usuario();
        }

        usuario.setUsuario(txtUsuario.getText());
        usuario.setNombreCompleto(txtNombre.getText());
        usuario.setPassword(txtPassword.getText());
        usuario.setRol(txtRol.getText());

        boolean resultado;

        if (usuario.getId() == 0) {
            resultado = usuarioService.save(usuario);
        } else {
            resultado = usuarioService.update(usuario);
        }

        volver();
    }

    @FXML
    private void volver() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/usuarios.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage =
                    (Stage) txtUsuario.getScene().getWindow();

            stage.setScene(scene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}