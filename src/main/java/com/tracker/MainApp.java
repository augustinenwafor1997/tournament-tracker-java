package com.tracker;

import com.tracker.config.GlobalConfig;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Initialize DB connection (change to your DB credentials)
        String jdbcUrl = "jdbc:mysql://localhost:3306/tournament_tracker?useSSL=false&serverTimezone=UTC";
        String dbUser = "your_db_user";
        String dbPass = "your_db_password";
        GlobalConfig.initialize(jdbcUrl, dbUser, dbPass);

        URL fxml = getClass().getResource("/com/tracker/ui/CreatePrize.fxml");
        FXMLLoader loader = new FXMLLoader(fxml);
        primaryStage.setTitle("Tournament Tracker - Create Prize");
        primaryStage.setScene(new Scene(loader.load()));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
