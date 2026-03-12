package mx.edu.utch.snake_game.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import mx.edu.utch.snake_game.FXMLUtils;
import mx.edu.utch.snake_game.HelloApplication;

import java.io.IOException;

public class MenuController {

    @FXML
    public void startGame() {
        try {
            HelloApplication.resetGameState();
            FXMLLoader loader = FXMLUtils.cargarFXML("hello-view.fxml");
            Scene scene = new Scene(loader.load(), HelloApplication.ancho * HelloApplication.espacioEsquina, HelloApplication.largo * HelloApplication.espacioEsquina);
            HelloApplication.mainStage.setScene(scene);
        } catch (IOException e) {
            HelloApplication.mostrarError("No se pudo iniciar el juego.  \nDetalles: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    public void abrirComoJugar() {
        try {
            FXMLLoader loader = FXMLUtils.cargarFXML("como-jugar.fxml");
            Scene scene = new Scene(loader.load(), HelloApplication.ancho * HelloApplication.espacioEsquina, HelloApplication.largo * HelloApplication.espacioEsquina);
            HelloApplication.mainStage.setScene(scene);
        } catch (IOException e) {
            HelloApplication.mostrarError("No se pudo abrir la vista '¿Cómo jugar?'\nDetalles: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void pedirNombreJugador() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/mx/edu/utch/snake_game/nombre-jugador.fxml"));
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load()));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void abrirRanking() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/mx/edu/utch/snake_game/ranking-view.fxml"));
            Scene scene = new Scene(loader.load(), HelloApplication.ancho * HelloApplication.espacioEsquina, HelloApplication.largo * HelloApplication.espacioEsquina);
            HelloApplication.mainStage.setScene(scene);
        } catch (Exception e) {
            HelloApplication.mostrarError("No se pudo abrir el ranking.\nDetalles: " + e.getMessage());
            e.printStackTrace();
        }
    }
}