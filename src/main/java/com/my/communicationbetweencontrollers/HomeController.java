package com.my.communicationbetweencontrollers;

import com.my.communicationbetweencontrollers.util.ExitAlert;
import com.my.communicationbetweencontrollers.util.SceneManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.Objects;

public class HomeController {

    /***************************************************
     * Esempio di background image con ImageView
     ***************************************************/

    @FXML
    private BorderPane borderPane;

    @FXML
    private ImageView bgImg;

    public void setBgImg(Image image) {
        bgImg.setImage(image);
    }

    public void initBackgroundImage(Image image) {
        bgImg.setImage(image);
        bgImg.setFitWidth(borderPane.getWidth());
        bgImg.setFitHeight(borderPane.getHeight());
        bgImg.setPreserveRatio(false); // permette deformazione
        bgImg.setSmooth(true);

        // borderPane.getChildren().addFirst(bgImg); // lo metti dietro gli altri nodi -> se usi FXML, assicurati che l'ImageView sia definito come primo figlio del BorderPane
        // Aggiorna dimensioni al resize
        borderPane.widthProperty().addListener((obs, oldW, newW) -> bgImg.setFitWidth(newW.doubleValue()));
        borderPane.heightProperty().addListener((obs, oldH, newH) -> bgImg.setFitHeight(newH.doubleValue()));

        /* Se invece vuoi usare direttamente lo stile CSS, puoi fare così:

        /*
        borderPane.setBackground(new Background(new BackgroundImage(
                images[0],
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(
                        100, 100,       // larghezza e altezza al 100% del nodo
                        true, true,     // misure in percentuale
                        false, false    // non preservare proporzioni, non cover
                )
        )));
         */

        /*
        ImageView bg = new ImageView(images[0]);
        bg.setFitWidth(borderPane.getWidth());
        bg.setFitHeight(borderPane.getHeight());
        bg.setPreserveRatio(false); // permette deformazione
        bg.setSmooth(true);

        borderPane.getChildren().add(0, bg); // lo metti dietro gli altri nodi

        // Aggiorna dimensioni al resize
        borderPane.widthProperty().addListener((obs, oldW, newW) -> bg.setFitWidth(newW.doubleValue()));
        borderPane.heightProperty().addListener((obs, oldH, newH) -> bg.setFitHeight(newH.doubleValue()));

        /* in alternativa, se si vuole usare direttamente l'URL dell'immagine, è possibile fare così:

        String url = Objects.requireNonNull(
                getClass().getResource("/img/img1.png")
        ).toExternalForm();
        System.out.println("URL immagine: " + url);
        borderPane.setStyle("-fx-background-image: url('" + url + "');");
        */
    }

    @FXML
    private ImageView imageView;
    private Image[] images;
    private int index = 0;

    @FXML
    public void initialize() {

        images = new Image[]{
                new Image(Objects.requireNonNull(getClass().getResourceAsStream("/img/img1.png"))),
                new Image(Objects.requireNonNull(getClass().getResourceAsStream("/img/img2.png")))
        };

        imageView.setImage(images[0]);

        initBackgroundImage(images[0]);
    }


    /***************************************************
     * Esempio di cambio immagine con ImageView
     ***************************************************/

    public void displayImage() {
        index = (index + 1) % images.length;
        imageView.setImage(images[index]);
    }

    /***************************************************
     * Esempio di ricezione dati da un altro controller
     ***************************************************/

    @FXML
    private Label label;

    public void displayUsername(String username) {
        label.setText("Hello: " + username);
    }

    /***************************************************
     * Esempio di logout con conferma
     ***************************************************/

    @FXML
    private VBox vBox;

    public void logout(ActionEvent event) {
        Stage stage = (Stage) vBox.getScene().getWindow();
        ExitAlert.exitConfirmation(stage);
        SceneManager.setLoggedIn(false);
    }

    /***************************************************
     * Esempio di submit con gestione eccezioni
     ***************************************************/

    @FXML
    private Label submitTextLabel;

    @FXML
    private TextField submitTextField;

    public void submit(ActionEvent event) {
        try {
            int number = Integer.parseInt(submitTextField.getText());
            submitTextLabel.setText("You entered: " + number);
        } catch (NumberFormatException e) {
            submitTextLabel.setText("Please enter a valid number.");
        } catch (Exception e) {
            submitTextLabel.setText("An error occurred: " + e.getMessage());
        }
    }

    /***************************************************
     * Esempio di checkbox e label per dimostrare l'attivazione
     ***************************************************/

    @FXML
    private CheckBox checkBox;

    @FXML
    private Label checkBoxLabel;

    public void activateCheckBox(ActionEvent event) {
        if (checkBox.isSelected()) {
            checkBoxLabel.setText("Checkbox is active");
        } else {
            checkBoxLabel.setText("Checkbox is inactive");
        }
    }

    /***************************************************
     * Esempio di radio button per dimostrare l'attivazione
     ***************************************************/

    @FXML
    private RadioButton firstRadioButton, secondRadioButton, thirdRadioButton;

    @FXML
    private Label radioButtonLabel;

    @FXML
    public void activateRadioButton(ActionEvent event) {
        if (firstRadioButton.isSelected()) {
            radioButtonLabel.setText("First radio button is active");
        } else if (secondRadioButton.isSelected()) {
            radioButtonLabel.setText("Second radio button is active");
        } else if (thirdRadioButton.isSelected()) {
            radioButtonLabel.setText("Third radio button is active");
        }
    }

}
