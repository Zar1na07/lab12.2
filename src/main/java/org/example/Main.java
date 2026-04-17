package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    Stage stage;

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        showLogin();
    }

    void showLogin() {
        LoginView view = new LoginView(this);
        stage.setScene(new Scene(view, 300, 250));
        stage.setTitle("Login");
        stage.show();
    }

    void showRegister() {
        stage.setScene(new Scene(new RegisterView(this), 300, 300));
    }

    void showWelcome(String name) {
        stage.setScene(new Scene(new WelcomeScreen(this, name), 300, 200));
    }

    public static void main(String[] args) {
        launch();
    }
}