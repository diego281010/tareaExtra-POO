package com.example.tareaextra;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class LoginController {
    @FXML
    private TextField username;
    @FXML
    private PasswordField password;


    @FXML
    private void ingresar() {
        if (username.getText().isEmpty() || password.getText().isEmpty()) {
            System.out.println("Fallo 1");
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Usuario no puede estar vacio.");
            alert.showAndWait();
            return;
        }

        if (username.getText().length() < 4) {
            System.out.println("Fallo 2");
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Usuario muy corto.");
            alert.showAndWait();
            return;
        }

        if (password.getText().length() < 4) {
            System.out.println("Fallo 2");
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Contraseña muy corta.");
            alert.showAndWait();
            return;
        }

        if (username.getText().equals("admin") && password.getText().equals("admin")) {

            try {
                FXMLLoader loader;
                loader = new FXMLLoader(LoginController.class.getResource("crud.fxml"));

                Scene scene = new Scene(loader.load(), 1080, 720);

                Stage stage = (Stage) username.getScene().getWindow();
                stage.setScene(scene);
                stage.show();

            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR, e.getMessage());
                alert.showAndWait();
                return;
            }
        }
    }
}
