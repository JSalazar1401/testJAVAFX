package com.ejemplo.tools;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.stage.Stage;

public class Navigator {
    private static final String base_path = "/pages/";

    public static  void goTo(ActionEvent ae, String viewName){
        try {
            String complete_route = base_path + viewName + ".fxml";
            FXMLLoader loader = new FXMLLoader(Navigator.class.getResource(complete_route));
            Parent newView = loader.load();
            Stage stage = (Stage) ((Node) ae.getSource()).getScene().getWindow();
            stage.getScene().setRoot(newView);
        } catch (IOException e) {
            System.out.println("Ocurrio un error en " + viewName);
            e.printStackTrace();
        }
    } 
}
