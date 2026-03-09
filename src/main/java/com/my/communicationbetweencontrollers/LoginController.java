package com.my.communicationbetweencontrollers;

import com.my.communicationbetweencontrollers.util.SceneManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    TextField usernameTextField;

    public void login() {

        // Recupera il nome utente dal campo di testo
        String username = usernameTextField.getText();

        // Cambia scena alla home e ottieni il loader per accedere al controller
        FXMLLoader loader = SceneManager.switchSceneWithLoader("home.fxml");
        // - Ottieni il controller della scena home
        HomeController homeController = loader.getController();

        // Passa il nome utente al controller home
        homeController.displayUsername(username);

        SceneManager.setLoggedIn(true);

    }
}
