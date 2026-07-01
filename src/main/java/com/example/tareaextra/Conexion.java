package com.example.tareaextra;

import javafx.scene.control.Alert;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
        public String url = "jdbc:postgresql://localhost:5432/hoja_vida_db";
        public String user = "postgres";
        public String password = "postgres";
        public Connection getConnection () {
            try {
                return DriverManager.getConnection(url, user, password);
            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR, e.getMessage());
                alert.showAndWait();
                System.out.println(e.getMessage());
            }
            return null;
        }

}
