package mx.edu.utch.snake_game.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import mx.edu.utch.snake_game.ConexionBD;
import mx.edu.utch.snake_game.HelloApplication;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RankingController {
    @FXML
    private ListView<String> rankingList;

    @FXML
    public void initialize() {
        ConexionBD.inicializarBD();
        rankingList.getItems().addAll(ConexionBD.obtenerTop10());
    }



    @FXML
    private void volverAlMenu(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/mx/edu/utch/snake_game/menu-view.fxml"));
            Scene scene = new Scene(loader.load(), HelloApplication.ancho * HelloApplication.espacioEsquina, HelloApplication.largo * HelloApplication.espacioEsquina);
            HelloApplication.mainStage.setScene(scene);
        } catch (Exception e) {
            HelloApplication.mostrarError("No se pudo volver al menú.\nDetalles: " + e.getMessage());
            e.printStackTrace();
        }
    }





}