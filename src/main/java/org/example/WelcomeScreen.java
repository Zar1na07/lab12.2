package org.example;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class WelcomeScreen extends VBox {

    public WelcomeScreen(Main app, String name) {

        Label text = new Label("Welcome, " + name);
        Button logout = new Button("Logout");

        logout.setOnAction(e -> app.showLogin());

        getChildren().addAll(text, logout);
        setSpacing(20);
    }
}
