package com.geometryvision;

import com.geometryvision.controller.GameLoop;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        GameLoop gameLoop = new GameLoop();
        Scene scene = new Scene(gameLoop, 800, 400);

        scene.setOnKeyPressed(e -> gameLoop.getInputHandler().handleKeyPress(e.getCode()));

        stage.setTitle("Geometry Vision");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

        gameLoop.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
