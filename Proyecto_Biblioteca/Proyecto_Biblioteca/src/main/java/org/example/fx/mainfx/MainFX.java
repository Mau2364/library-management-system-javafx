package org.example.fx.mainfx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.repository.UsuarioRepository;
import org.example.service.AuthService;
import org.example.service.UsuarioService;
import org.example.fx.controllerfx.LoginController;

public class MainFX extends Application {

    @Override
    public void start(Stage stage) {
        try {


            UsuarioRepository usuarioRepository = new UsuarioRepository();
            UsuarioService usuarioService = new UsuarioService(usuarioRepository);
            AuthService authService = new AuthService(usuarioService);


            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/login.fxml")
            );

            Scene scene = new Scene(loader.load());


            scene.getStylesheets().add(
                    getClass().getResource("/css/style.css").toExternalForm()
            );


            LoginController controller = loader.getController();
            controller.setAuthService(authService);


            stage.setTitle("Login - Biblioteca");
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.setResizable(true);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}