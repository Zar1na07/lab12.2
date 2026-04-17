package org.example;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.control.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.io.*;

public class LoginView extends VBox {
    public LoginView(Main app) {
        Label user = new Label("Username");
        user.setFont(Font.font("Courier New", FontWeight.BOLD, 15));
        TextField username = new TextField();
        username.setPromptText("Username");
        Label pass = new Label("Password");
        pass.setFont(Font.font("Courier New", FontWeight.BOLD, 15));
        PasswordField password = new PasswordField();
        password.setPromptText("Password");

        Label msg=new Label();
        msg.setStyle("-fx-text-fill: red;");

        Button login = new Button("Login");
        Button register = new Button("Register");
        login.setOnAction(e -> {
            if (check(username.getText(), password.getText())) {
                app.showWelcome(username.getText());
            } else {
                msg.setText("Wrong login");
            }
        });
        register.setOnAction(e -> app.showRegister());

        getChildren().addAll(user,username,pass, password, login, register,msg);
    }
    public boolean check(String username, String password) {
        try (BufferedReader br = new BufferedReader(new FileReader("users.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] user = line.split("\\|");
                if (user[0].equals(username) && user[1].equals(password)) {
                    return true;
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return false;
    }
}
