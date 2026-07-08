package org.example.crud_videojuegos.controlador;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {
    @FXML private TextField username;
    @FXML private PasswordField password;

    @FXML private void Ingresar(ActionEvent event)throws IOException{
        String usuario = username.getText();
        String contrasena = password.getText();
        if(usuario.isEmpty() || contrasena.isEmpty()){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Ingresar todos los campos");
            alert.showAndWait();
        }
        if(usuario.equals("Admin") && contrasena.equals("1234")){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Bienvenido");
            alert.setHeaderText(null);
            alert.setContentText("Inicio de sesion exitosamente");
            alert.showAndWait();
            Parent root = FXMLLoader.load(getClass().getResource("//Aqui va el CRUDController"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();

        }else{
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error de Inicio de Sesion");
            alert.setHeaderText(null);
            alert.setContentText("Datos Ingresados incorrectamente, vuelva a intentarlo");
            alert.showAndWait();
            username.clear();
            password.clear();
        }
    }

}
