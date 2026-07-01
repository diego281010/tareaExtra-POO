module com.example.tareaextra {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.tareaextra to javafx.fxml;
    exports com.example.tareaextra;
}