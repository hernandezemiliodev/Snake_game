package mx.edu.utch.snake_game.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import mx.edu.utch.snake_game.HelloApplication;

public class NombreJugadorController {

    @FXML
    private TextField nombreField;

    public static String nombreJugador;

    @FXML
    private void continuar() {
        String nombre = nombreField.getText().trim();
        if (nombre.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText("Nombre vacío");
            alert.setContentText("Por favor ingresa tu nombre.");
            alert.show();
            return;
        }

        nombreJugador = nombre;

        try {
            HelloApplication.resetGameState();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/mx/edu/utch/snake_game/hello-view.fxml"));
            Scene scene = new Scene(loader.load(), HelloApplication.ancho * HelloApplication.espacioEsquina, HelloApplication.largo * HelloApplication.espacioEsquina);
            HelloApplication.mainStage.setScene(scene);

            // Cerrar esta ventana
            ((Stage) nombreField.getScene().getWindow()).close();
        } catch (Exception e) {
            HelloApplication.mostrarError("No se pudo cargar la vista del juego.\nDetalles: " + e.getMessage());
            e.printStackTrace();
        }
    }
}