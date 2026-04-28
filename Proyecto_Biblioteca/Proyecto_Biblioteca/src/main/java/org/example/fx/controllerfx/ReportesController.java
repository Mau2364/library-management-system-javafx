package org.example.fx.controllerfx;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.DatePicker;
import javafx.stage.Stage;
import org.example.conexion.Conexion;
import org.example.fx.util.SceneManager;
import org.example.fx.util.Session;
import org.example.model.Usuario;
import org.example.service.AuthService;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;

public class ReportesController {

    private AuthService authService;

    Usuario usuario = Session.usuarioActual;
    public void setAuthService(AuthService authService) {
        this.authService = authService;
    }
    @FXML private BarChart<String, Number> chartLibrosMasPrestados;
    @FXML private PieChart chartDisponibles;
    @FXML private BarChart<String, Number> chartPrestamosPorMes;
    @FXML private BarChart<String, Number> chartSocios;
    @FXML private javafx.scene.layout.VBox root;

    @FXML private DatePicker fechaInicio;
    @FXML private DatePicker fechaFin;

    public void initialize() {
        cargarTodo(null, null);
    }

    @FXML
    private void filtrar() {
        LocalDate inicio = fechaInicio.getValue();
        LocalDate fin = fechaFin.getValue();

        cargarTodo(inicio, fin);
    }

    private void cargarTodo(LocalDate inicio, LocalDate fin) {
        chartLibrosMasPrestados.getData().clear();
        chartDisponibles.getData().clear();
        chartPrestamosPorMes.getData().clear();
        chartSocios.getData().clear();

        cargarLibrosMasPrestados(inicio, fin);
        cargarDisponibles();
        cargarPrestamosPorMes(inicio, fin);
        cargarSocios(inicio, fin);
    }

    private void cargarLibrosMasPrestados(LocalDate inicio, LocalDate fin) {

        XYChart.Series<String, Number> serie = new XYChart.Series<>();
        serie.setName("Libros más prestados");

        String sql = """
            SELECT l.titulo, COUNT(*) total
            FROM prestamos p
            JOIN libros l ON p.libro_isbn = l.isbn
            WHERE (? IS NULL OR fecha_prestamo >= ?)
            AND (? IS NULL OR fecha_prestamo <= ?)
            GROUP BY l.titulo
            ORDER BY total DESC
            LIMIT 5
        """;

        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setObject(1, inicio);
            stmt.setObject(2, inicio);
            stmt.setObject(3, fin);
            stmt.setObject(4, fin);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                serie.getData().add(
                        new XYChart.Data<>(
                                rs.getString("titulo"),
                                rs.getInt("total")
                        )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        chartLibrosMasPrestados.getData().add(serie);
    }

    private void cargarDisponibles() {

        String sql = """
            SELECT 
                SUM(disponibles) disponibles,
                SUM(ejemplares - disponibles) prestados
            FROM libros
        """;

        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {

                chartDisponibles.getData().add(
                        new PieChart.Data(
                                "Disponibles",
                                rs.getInt("disponibles")
                        )
                );

                chartDisponibles.getData().add(
                        new PieChart.Data(
                                "Prestados",
                                rs.getInt("prestados")
                        )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void cargarPrestamosPorMes(LocalDate inicio, LocalDate fin) {

        XYChart.Series<String, Number> serie = new XYChart.Series<>();
        serie.setName("Préstamos por mes");

        String sql = """
            SELECT MONTH(fecha_prestamo) mes, COUNT(*) total
            FROM prestamos
            WHERE (? IS NULL OR fecha_prestamo >= ?)
            AND (? IS NULL OR fecha_prestamo <= ?)
            GROUP BY mes
            ORDER BY mes
        """;

        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setObject(1, inicio);
            stmt.setObject(2, inicio);
            stmt.setObject(3, fin);
            stmt.setObject(4, fin);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                serie.getData().add(
                        new XYChart.Data<>(
                                "Mes " + rs.getInt("mes"),
                                rs.getInt("total")
                        )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        chartPrestamosPorMes.getData().add(serie);
    }

    private void cargarSocios(LocalDate inicio, LocalDate fin) {

        XYChart.Series<String, Number> serie = new XYChart.Series<>();
        serie.setName("Socios con más préstamos");

        String sql = """
            SELECT s.nombre, COUNT(*) total
            FROM prestamos p
            JOIN socios s ON p.socio_id = s.id
            WHERE (? IS NULL OR fecha_prestamo >= ?)
            AND (? IS NULL OR fecha_prestamo <= ?)
            GROUP BY s.nombre
            ORDER BY total DESC
            LIMIT 5
        """;

        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setObject(1, inicio);
            stmt.setObject(2, inicio);
            stmt.setObject(3, fin);
            stmt.setObject(4, fin);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                serie.getData().add(
                        new XYChart.Data<>(
                                rs.getString("nombre"),
                                rs.getInt("total")
                        )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        chartSocios.getData().add(serie);
    }

    @FXML
    private void volver(javafx.event.ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/menu.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = (Stage)
                    ((javafx.scene.Node) event.getSource())
                            .getScene()
                            .getWindow();

            stage.setScene(scene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}