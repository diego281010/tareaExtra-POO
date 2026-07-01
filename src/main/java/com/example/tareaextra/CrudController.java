package com.example.tareaextra;

import javafx.collections.FXCollections;
import javafx.collections.ObservableArray;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.sql.*;

public class CrudController {
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtApellido;
    @FXML
    private TextField txtEmail;
    @FXML
    private TextField txtTelefono;
    @FXML
    private RadioButton rbMasculino;
    @FXML
    private RadioButton rbFemenino;
    @FXML
    private RadioButton rbOtro;
    @FXML
    private ComboBox<String> cbInstruccion;
    @FXML
    private ToggleGroup grupoGenero;

    private ObservableList<HojaVida> listaHoja;
    @FXML
    private TableView<HojaVida> tbRegistros;
    @FXML
    private TableColumn<HojaVida, String> colId;
    @FXML
    private TableColumn<HojaVida, String> colNombre;
    @FXML
    private TableColumn<HojaVida, String> colApellido;
    @FXML
    private TableColumn<HojaVida, String> colCorreo;
    @FXML
    private TableColumn<HojaVida, String> colTelefono;
    @FXML
    private TableColumn<HojaVida, String> colGenero;
    @FXML
    private TableColumn<HojaVida, String> colInstruccion;

    Conexion conn = new Conexion();

    private int idSeleccionado = -1;
    @FXML
    private void initialize() {

        listaHoja = FXCollections.observableArrayList();
        cbInstruccion.getItems().addAll("Primaria", "Secundaria", "Superior");
        configurarTabla();

        tbRegistros.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                idSeleccionado = newValue.getId();
                txtNombre.setText(newValue.getNombre());
                txtApellido.setText(newValue.getApellido());
                txtEmail.setText(newValue.getCorreo());
                txtTelefono.setText(newValue.getTelefono());
                cbInstruccion.setValue(newValue.getInstruccion());
                String genero = newValue.getGenero();
                grupoGenero.selectToggle(genero.equalsIgnoreCase("Masculino") ? rbMasculino : genero.equalsIgnoreCase("Femenino") ? rbFemenino : rbOtro);
            }
        });
        mostrar();

    }

    private void configurarTabla() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));
        colCorreo.setCellValueFactory(new PropertyValueFactory<>("correo"));
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colGenero.setCellValueFactory(new PropertyValueFactory<>("genero"));
        colInstruccion.setCellValueFactory(new PropertyValueFactory<>("instruccion"));
    }

    private void mostrar() {
        String sql = "SELECT * FROM hoja_vida";
        listaHoja.clear();
        try (Connection connection = conn.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while(rs.next()) {
                HojaVida hojaVida = new HojaVida();
                hojaVida.setId(rs.getInt("id"));
                hojaVida.setNombre(rs.getString("nombres"));
                hojaVida.setApellido(rs.getString("apellidos"));
                hojaVida.setCorreo(rs.getString("correo"));
                hojaVida.setTelefono(rs.getString("telefono"));
                hojaVida.setGenero(rs.getString("genero"));
                hojaVida.setInstruccion(rs.getString("nivel_instruccion"));

                listaHoja.add(hojaVida);
            }
            tbRegistros.setItems(listaHoja);
        } catch (Exception e) {
            System.out.println("Error al cargar db hoja vida: 1" + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void limpiar() {
        try {
            txtNombre.clear();
            txtApellido.clear();
            txtEmail.clear();
            txtTelefono.clear();
            cbInstruccion.setValue(null);
            grupoGenero.getSelectedToggle().setSelected(false);
        } catch (Exception e) {
            return;
        }
    }

    @FXML
    private void guardar() {
        String sql = "INSERT INTO hoja_vida (nombres, apellidos, correo, telefono, genero, nivel_instruccion) VALUES (?, ?, ?, ?, ?, ?)";
        if (txtNombre.getText().isEmpty() || txtApellido.getText().isEmpty() || txtEmail.getText().isEmpty() || txtTelefono.getText().isEmpty() || grupoGenero.getSelectedToggle() == null || cbInstruccion == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Completa todos los campos.");
            alert.showAndWait();
            return;
        }

        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setString(1, txtNombre.getText());
            ps.setString(2, txtApellido.getText());
            ps.setString(3, txtEmail.getText());
            ps.setString(4, txtTelefono.getText());
            ps.setString(5, rbMasculino.isSelected() ? "Masculino" : rbFemenino.isSelected() ? "Femenino" : "Otro");
            ps.setString(6, cbInstruccion.getValue());

            ps.executeUpdate();
            mostrar();
        } catch (Exception e) {
            System.out.println("Error al cargar db hoja vida: 2" + e.getMessage());
        }
    }

    @FXML
    private void editar() {
        String sql = "UPDATE hoja_vida SET nombres=?, apellidos=?, correo=?, telefono=?, genero=?, nivel_instruccion=? WHERE id = ?";
        if (txtNombre.getText().isEmpty() || txtApellido.getText().isEmpty() || txtEmail.getText().isEmpty() || txtTelefono.getText().isEmpty() || grupoGenero.getSelectedToggle() == null || cbInstruccion == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Completa todos los campos.");
            alert.showAndWait();
            return;
        }

        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(7, idSeleccionado);
            ps.setString(1, txtNombre.getText());
            ps.setString(2, txtApellido.getText());
            ps.setString(3, txtEmail.getText());
            ps.setString(4, txtTelefono.getText());
            ps.setString(5, rbMasculino.isSelected() ? "Masculino" : rbFemenino.isSelected() ? "Femenino" : "Otro");
            ps.setString(6, cbInstruccion.getValue());

            ps.executeUpdate();
            mostrar();
        } catch (Exception e) {
            System.out.println("Error al cargar db hoja vida: 2" + e.getMessage());
        }
    }

    @FXML
    private void eliminar() {
        String sql = "DELETE FROM hoja_vida WHERE id = ?";

        try (PreparedStatement ps = conn.getConnection().prepareStatement(sql)) {
            ps.setInt(1, idSeleccionado);

            ps.executeUpdate();
            mostrar();
        } catch (Exception e) {
            System.out.println("Error al cargar db hoja vida: 3" + e.getMessage());
        }
    }

    @FXML
    private void retroceder() {
        try {
            FXMLLoader loader;
            loader = new FXMLLoader(LoginController.class.getResource("login.fxml"));

            Scene scene = new Scene(loader.load(), 320, 240);

            Stage stage = (Stage) txtNombre.getScene().getWindow();
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, e.getMessage());
            alert.showAndWait();
            return;
        }
    }
}
