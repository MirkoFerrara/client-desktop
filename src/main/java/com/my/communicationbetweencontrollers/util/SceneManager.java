package com.my.communicationbetweencontrollers.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class SceneManager {

    private static boolean loggedIn = false;

    public static void setLoggedIn(boolean value) {
        loggedIn = value;
    }

    public static boolean isLoggedIn() {
        return loggedIn;
    }

    private static Stage stage;

    private SceneManager() {} // blocca nuove istanze

    public static void setStage(Stage stage) {
        SceneManager.stage = stage;
        setIcon(stage);
    }

    private static void setIcon(Stage stage) {
        try {
            stage.getIcons().add(new Image(
                    SceneManager.class.getResourceAsStream("/img/icon.png")
            ));
        } catch (Exception e) {
            System.err.println("Icon not found: " + e.getMessage());
        }
    }

    public static void switchScene(String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource("/fxml/" + fxml));
            Parent root = loader.load();

            Scene scene = new Scene(root);
            stage.setScene(scene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static FXMLLoader switchSceneWithLoader(String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource("/fxml/" + fxml));
            Parent root = loader.load();

            Scene scene = new Scene(root);
            stage.setScene(scene);

            return loader;

        } catch (Exception e) {
            throw new RuntimeException("Cannot load FXML: " + fxml, e);
        }
    }

    public static void openNewWindow(String fxml, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource(fxml));
            Parent root = loader.load();

            Stage newStage = new Stage();
            newStage.setTitle(title);
            newStage.setScene(new Scene(root));

            newStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}