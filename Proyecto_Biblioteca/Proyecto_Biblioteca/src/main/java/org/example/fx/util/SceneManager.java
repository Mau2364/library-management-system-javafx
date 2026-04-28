package org.example.fx.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.fx.controllerfx.LoginController;
import org.example.fx.controllerfx.RegistroController;
import org.example.service.AuthService;

public class SceneManager {

    public static void cambiarEscena(Stage stage, String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    SceneManager.class.getResource(fxml)
            );
            Parent root = loader.load();
            stage.getScene().setRoot(root);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void cambiarEscenaConAuth(Stage stage, String fxml, AuthService authService) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    SceneManager.class.getResource(fxml)
            );

            Parent root = loader.load();

            Object controller = loader.getController();

            if (controller instanceof org.example.fx.controllerfx.LoginController) {
                ((org.example.fx.controllerfx.LoginController) controller)
                        .setAuthService(authService);
            }

            if (controller instanceof org.example.fx.controllerfx.RegistroController) {
                ((org.example.fx.controllerfx.RegistroController) controller)
                        .setAuthService(authService);
            }

            stage.getScene().setRoot(root);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
