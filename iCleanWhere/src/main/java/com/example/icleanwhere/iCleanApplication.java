package com.example.icleanwhere;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class iCleanApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                iCleanApplication.class.getResource("/com/example/icleanwhere/fxml/personnel.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1920, 1000);

        String css = iCleanApplication.class
                .getResource("/com/example/icleanwhere/css/style1.css")
                .toExternalForm();
        scene.getStylesheets().add(css);

        stage.setTitle("iCleanWhere");
        stage.setScene(scene);
        stage.show();
    }
}