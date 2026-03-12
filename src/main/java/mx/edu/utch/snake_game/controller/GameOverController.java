package mx.edu.utch.snake_game.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import mx.edu.utch.snake_game.FXMLUtils;
import mx.edu.utch.snake_game.HelloApplication;
import mx.edu.utch.snake_game.ConexionBD;
import java.io.IOException;
import mx.edu.utch.snake_game.controller.NombreJugadorController;

public class GameOverController {

    @FXML
    public void restartGame() {
        try {


            HelloController.gameLoop.stop();
            HelloApplication.resetGameState();

            FXMLLoader loader = FXMLUtils.cargarFXML("hello-view.fxml");
            Scene scene = new Scene(loader.load(), HelloApplication.ancho * HelloApplication.espacioEsquina, HelloApplication.largo * HelloApplication.espacioEsquina);
            HelloApplication.mainStage.setScene(scene);
        } catch (IOException e) {
            HelloApplication.mostrarError("No se pudo cargar la vista del juego.\nDetalles: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    public void goToMenu() {
        try {

            ConexionBD.guardarPuntaje(NombreJugadorController.nombreJugador, HelloApplication.puntajeActual);

            HelloController.gameLoop.stop();
            HelloApplication.yaMostradoGameOver = false;

            FXMLLoader loader = FXMLUtils.cargarFXML("menu-view.fxml");
            Scene scene = new Scene(loader.load(), 600, 600);
            HelloApplication.mainStage.setScene(scene);
        } catch (IOException e) {
            HelloApplication.mostrarError("No se pudo cargar el menú principal.\nDetalles: " + e.getMessage());
            e.printStackTrace();
        }
    }
}