package mx.edu.utch.snake_game;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class HelloApplication extends Application {

    public static int velocidad = 5;
    public static int puntajeActual = 0;
    public static int colorComida = 5;
    public static int ancho = 20;
    public static int largo = 20;
    public static int comidax = 0;
    public static int comiday = 0;
    public static int espacioEsquina = 25;
    public static Dir direccion = Dir.izquierda;
    public static boolean gameOver = false;
    public static boolean yaMostradoGameOver = false;
    public static Random random = new Random();

    public enum Dir {
        izquierda, derecha, arriba, abajo
    }

    public static List<Esquina> viborita = new ArrayList<>();

    public static class Esquina {
        int x;

        int y;

        public Esquina(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static Stage mainStage;


    @Override

    public void start(Stage stage) {
        mainStage = stage;
        try {
            FXMLLoader fxmlLoader = FXMLUtils.cargarFXML("menu-view.fxml");

            Scene scene = new Scene(fxmlLoader.load(), 600, 600);

            stage.setTitle("Snake Game");

            stage.setScene(scene);
            stage.show();

        } catch (IOException e) {
            mostrarError("No se pudo cargar el menú principal.\nDetalles: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void tick(javafx.scene.canvas.GraphicsContext gc) {if (gameOver) {

        if (gameOver) {
            if (!yaMostradoGameOver) {
                yaMostradoGameOver = true;
                try {
                    FXMLLoader loader = FXMLUtils.cargarFXML("gameover-view.fxml");
                    Scene scene = new Scene(loader.load(), 600, 600);
                    HelloApplication.mainStage.setScene(scene);
                } catch (IOException e) {
                    mostrarError("No se pudo cargar la pantalla de Game Over.\nDetalles: " + e.getMessage());
                    e.printStackTrace();
                }
            }
            return;
        }


    }

        for (int i = viborita.size() - 1; i >= 1; i--) {
            viborita.get(i).x = viborita.get(i - 1).x;
            viborita.get(i).y = viborita.get(i - 1).y;
        }

        switch (direccion) {
            case arriba:
                viborita.get(0).y--;
                if (viborita.get(0).y < 0) gameOver = true;
                break;
            case abajo:
                viborita.get(0).y++;
                if (viborita.get(0).y > largo) gameOver = true;
                break;
            case izquierda:
                viborita.get(0).x--;
                if (viborita.get(0).x < 0) gameOver = true;
                break;
            case derecha:
                viborita.get(0).x++;
                if (viborita.get(0).x > ancho) gameOver = true;
                break;

        }

        if (comidax == viborita.get(0).x && comiday == viborita.get(0).y) {
            viborita.add(new Esquina(-1, -1));
            newComida();
        }

        for (int i = 1; i < viborita.size(); i++) {
            if (viborita.get(0).x == viborita.get(i).x && viborita.get(0).y == viborita.get(i).y) {
                gameOver = true;
            }
        }

        gc.setFill(javafx.scene.paint.Color.BLACK);
        gc.fillRect(0, 0, ancho * espacioEsquina, largo * espacioEsquina);


        gc.setFill(javafx.scene.paint.Color.WHITE);
        gc.setFont(new javafx.scene.text.Font("", 30));
        gc.fillText("Puntuaje: " + (velocidad - 6), 10, 30);

        javafx.scene.paint.Color cc = javafx.scene.paint.Color.WHITE;
        switch (colorComida) {
            case 0: cc = javafx.scene.paint.Color.PURPLE; break;
            case 1: cc = javafx.scene.paint.Color.LIGHTBLUE; break;
            case 2: cc = javafx.scene.paint.Color.YELLOW; break;
            case 3: cc = javafx.scene.paint.Color.PINK; break;
            case 4: cc = javafx.scene.paint.Color.ORANGE; break;
        }

        gc.setFill(cc);
        gc.fillOval(comidax * espacioEsquina, comiday * espacioEsquina, espacioEsquina, espacioEsquina);

        for (Esquina c : viborita) {
            gc.setFill(javafx.scene.paint.Color.LIGHTGREEN);
            gc.fillRect(c.x * espacioEsquina, c.y * espacioEsquina, espacioEsquina - 1, espacioEsquina - 1);
            gc.setFill(javafx.scene.paint.Color.GREEN);
            gc.fillRect(c.x * espacioEsquina, c.y * espacioEsquina, espacioEsquina - 2, espacioEsquina - 2);
        }
    }

    public static void newComida() {
        start: while (true) {
            comidax = random.nextInt(ancho);
            comiday = random.nextInt(largo);

            for (Esquina c : viborita) {
                if (c.x == comidax && c.y == comiday) {
                    continue start;
                }
            }

            colorComida = random.nextInt(5);
            velocidad++;
            puntajeActual++;
            break;
        }
    }

    public static void main(String[] args) {
        launch();
    }





    public static void resetGameState() {
        viborita.clear();
        puntajeActual = 0;
        velocidad = 5;
        gameOver = false;
        yaMostradoGameOver = false;
        direccion = Dir.izquierda;

        // Agregar cabeza inicial
        viborita.add(new Esquina(ancho / 2, largo / 2));
        viborita.add(new Esquina(ancho / 2, largo / 2));
        viborita.add(new Esquina(ancho / 2, largo / 2));

        newComida();
    }
    public static void mostrarError(String mensaje) {
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
        alert.setTitle("Error de carga");
        alert.setHeaderText("Ocurrió un problema");
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}