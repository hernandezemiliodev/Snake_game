package mx.edu.utch.snake_game.controller;

import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import mx.edu.utch.snake_game.HelloApplication;

public class HelloController {
    public static AnimationTimer gameLoop;
    @FXML
    private Canvas canvas;

    private GraphicsContext gc;

    @FXML
    public void initialize() {
        gc = canvas.getGraphicsContext2D();

        HelloApplication.newComida();
        HelloApplication.viborita.add(new HelloApplication.Esquina(HelloApplication.ancho / 2, HelloApplication.largo / 2));
        HelloApplication.viborita.add(new HelloApplication.Esquina(HelloApplication.ancho / 2, HelloApplication.largo / 2));
        HelloApplication.viborita.add(new HelloApplication.Esquina(HelloApplication.ancho / 2, HelloApplication.largo / 2));

        gameLoop = new AnimationTimer() {
            long lastTick = 0;

            @Override
            public void handle(long now) {
                if (lastTick == 0) {
                    lastTick = now;
                    HelloApplication.tick(gc);
                    return;
                }
                if (now - lastTick > 1000000000 / HelloApplication.velocidad) {
                    lastTick = now;
                    HelloApplication.tick(gc);
                }
            }
        };
        gameLoop.start();


        Platform.runLater(() -> {
            canvas.getScene().addEventFilter(KeyEvent.KEY_PRESSED, key -> {
                if (key.getCode() == KeyCode.W) HelloApplication.direccion = HelloApplication.Dir.arriba;
                if (key.getCode() == KeyCode.A) HelloApplication.direccion = HelloApplication.Dir.izquierda;
                if (key.getCode() == KeyCode.S) HelloApplication.direccion = HelloApplication.Dir.abajo;
                if (key.getCode() == KeyCode.D) HelloApplication.direccion = HelloApplication.Dir.derecha;
            });
        });
    }
}