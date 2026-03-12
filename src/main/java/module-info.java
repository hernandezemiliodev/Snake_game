module mx.edu.utch.snake_game {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires java.desktop;
    requires java.sql;

    opens mx.edu.utch.snake_game to javafx.fxml;
    exports mx.edu.utch.snake_game;
    exports mx.edu.utch.snake_game.controller;
    opens mx.edu.utch.snake_game.controller to javafx.fxml;
}