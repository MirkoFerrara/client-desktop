module com.my.communicationbetweencontrollers {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.my.communicationbetweencontrollers to javafx.fxml;
    exports com.my.communicationbetweencontrollers;
    exports com.my.communicationbetweencontrollers.util;
    opens com.my.communicationbetweencontrollers.util to javafx.fxml;
}