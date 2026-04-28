package org.example.fx.controllerfx;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.model.Socio;
import org.example.repository.SocioRepository;
import org.example.service.SocioService;

public class AgregarSocioController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtEmail;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtDireccion;
    @FXML private TextField txtEstado;

    private SocioService socioService;
    private Socio socio;

    public void initialize() {
        socioService = new SocioService(new SocioRepository());
    }

    public void setSocio(Socio socio) {
        this.socio = socio;

        txtNombre.setText(socio.getNombre());
        txtEmail.setText(socio.getEmail());
        txtTelefono.setText(socio.getTelefono());
        txtDireccion.setText(socio.getDireccion());
        txtEstado.setText(socio.getEstado());
    }

    @FXML
    private void guardar() {

        if (socio == null) {
            socio = new Socio();
        }

        socio.setNombre(txtNombre.getText());
        socio.setEmail(txtEmail.getText());
        socio.setTelefono(txtTelefono.getText());
        socio.setDireccion(txtDireccion.getText());
        socio.setEstado(txtEstado.getText());
        socio.setFechaRegistro(java.time.LocalDate.now());

        boolean resultado;

        if (socio.getId() == 0) {
            resultado = socioService.save(socio);
        } else {
            resultado = socioService.update(socio);
        }

        volver();
    }

    @FXML
    private void volver() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/socios.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage =
                    (Stage) txtNombre.getScene().getWindow();

            stage.setScene(scene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}