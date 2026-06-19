package com.taskmanager;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApplication extends Application {
    @Override
    public void start(Stage s) throws Exception {
        Scene sc = new Scene(FXMLLoader.load(getClass().getResource("/view/telaPrincipal.fxml")), 800, 500);
        s.setTitle("Task Manager");
        s.setScene(sc);
        s.show();
    }

    public static void main(String[] a) {
        launch(a);
    }
}