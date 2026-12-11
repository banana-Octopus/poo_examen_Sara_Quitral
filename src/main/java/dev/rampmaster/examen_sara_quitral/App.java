package dev.rampmaster.examen_sara_quitral;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


import java.net.URL;

public class App extends Application {
    private static final String VISTA_PRINCIPAL = "/home/banana/IdeaProjects/poo_examen_Sara_Quitral/src/main/resources/dev/rampmaster/examen_sara_quitral/view.fxml";


    @Override
    public void start(Stage primaryStage) throws Exception {
        URL vista = App.class.getResource(VISTA_PRINCIPAL);
        if (vista == null) {
            throw new IllegalStateException("No se encontró la vista principal: " + VISTA_PRINCIPAL);
        }
        Parent root = FXMLLoader.load(vista);
        stage.setTitle("Dinosaurios Cipriano Spa");
        stage.setScene(new Scene(root));
        stage.show();
    }
}
