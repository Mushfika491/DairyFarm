package com.example.dairyfarm;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class AppLauncherClass extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(AppLauncherClass.class.getResource("mushfika/OperationManager/DeleteDairyFarmerAccount.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("DairyFarm");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}