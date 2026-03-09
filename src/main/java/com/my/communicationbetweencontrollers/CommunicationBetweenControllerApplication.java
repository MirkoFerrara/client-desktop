package com.my.communicationbetweencontrollers;

import com.my.communicationbetweencontrollers.util.ExitAlert;
import com.my.communicationbetweencontrollers.util.SceneManager;
import javafx.application.Application;

import javafx.scene.image.Image;
import javafx.stage.Stage;

public class CommunicationBetweenControllerApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        SceneManager.setStage(stage);
        SceneManager.switchScene("login.fxml");
        stage.setTitle("Hello!");
        stage.show();

        stage.setOnCloseRequest(event -> {
            event.consume();
            ExitAlert.exitConfirmation(stage);
        });
    }
}