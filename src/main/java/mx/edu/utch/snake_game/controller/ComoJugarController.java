package mx.edu.utch.snake_game.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import mx.edu.utch.snake_game.FXMLUtils;
import mx.edu.utch.snake_game.HelloApplication;

import java.io.IOException;

public class ComoJugarController {

    @FXML
    public void volverMenu() {
        try {
            FXMLLoader loader = FXMLUtils.cargarFXML("menu-view.fxml");
            Scene scene = new Scene(loader.load(), HelloApplication.ancho * HelloApplication.espacioEsquina, HelloApplication.largo * HelloApplication.espacioEsquina);
            HelloApplication.mainStage.setScene(scene);
        } catch (IOException e) {
            HelloApplication.mostrarError("No se pudo volver al menú principal.\nDetalles: " + e.getMessage());
            e.printStackTrace();
        }

    }

}