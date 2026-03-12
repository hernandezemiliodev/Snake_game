package mx.edu.utch.snake_game;

import javafx.fxml.FXMLLoader;
import java.io.IOException;
import java.net.URL;



public class FXMLUtils {

    public static FXMLLoader cargarFXML(String ruta) throws IOException {
        URL recurso = FXMLUtils.class.getResource("/mx/edu/utch/snake_game/" + ruta);

        if (recurso == null) {
            throw new IOException("No se encontró el recurso en la ruta: " + ruta);
        }
        return new FXMLLoader(recurso);
    }
}