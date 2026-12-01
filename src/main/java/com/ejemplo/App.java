package com.ejemplo;
import java.io.IOException;
import java.sql.Connection;

import com.ejemplo.DataBase.DBConnection;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage){
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/pages/ejemplo.fxml"));
        try {
            Parent root = loader.load();
            Scene scene = new Scene(root, 800, 600);
            scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());
            stage.setTitle("Mi primera App :)");
            stage.setScene(scene);
            stage.setFullScreen(true);
            stage.show();
        } catch (IOException e) {
            System.err.println("No se encontro el archivo a cargar :C");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch();
    }

}