package com.example.demoappgal;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class HelloController{
    // Este método abrirá la nueva ventana
    public void abrirFormulario() {
        try {
            // ¡Corregido el nombre exacto del archivo!
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Formulario.fxml"));
            Parent root = fxmlLoader.load();

            Stage ventanaFormulario = new Stage();
            ventanaFormulario.setTitle("Registrar Ave");
            ventanaFormulario.setScene(new Scene(root));
            ventanaFormulario.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    } // Cierra el método abrirFormulario

}// Cierra la clase HelloController (¡Esta debe ser la última línea de tu archivo!)