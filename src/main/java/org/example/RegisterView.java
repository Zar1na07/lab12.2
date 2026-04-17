package org.example;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import org.w3c.dom.Text;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class RegisterView extends VBox {
    public RegisterView(Main app) {

        Label user = new Label("Username");
        user.setFont(Font.font("Calibri", FontWeight.BOLD, 10));

        TextField username = new TextField();
        username.setPromptText("Username");
        Label email1 = new Label("Email");
        email1.setFont(Font.font("Calibri", FontWeight.BOLD, 10));
        TextField email = new TextField();
        email.setPromptText("Email");
        Label pass = new Label("Password");
        pass.setFont(Font.font("Calibri", FontWeight.BOLD, 10));
        PasswordField password = new PasswordField();
        password.setPromptText("Password");
        Label conpass = new Label("Confirm Password");
        conpass.setFont(Font.font("Calibri", FontWeight.BOLD, 10));
        PasswordField confirmPassword = new PasswordField();
        confirmPassword.setPromptText("Confirm Password");

        Label msg = new Label();
        Button register = new Button("Register");
        register.setOnAction(e -> {
            if(username.getText().isEmpty() || email.getText().isEmpty() || password.getText().isEmpty() || confirmPassword.getText().isEmpty()) {
                msg.setText("Please fill all the fields");
            }
            else if(!password.getText().equals(confirmPassword.getText())) {
                msg.setText("Passwords do not match");
            }
            else if(userExists(username.getText())) {
                msg.setText("Username already exists");
            }
            else{
                save(username.getText(),password.getText(),email.getText());
                app.showLogin();
            }
        });
        getChildren().addAll(user,username,email1, email,pass, password,conpass,confirmPassword, register,msg);
        setSpacing(10);
    }
    void save(String username, String password, String email) {
        try(BufferedWriter rd=new BufferedWriter(new FileWriter("users.txt",true))){
            rd.write(username+"|"+password+"|"+email);
            rd.newLine();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    boolean userExists(String username) {
        try (BufferedReader br = new BufferedReader(new FileReader("users.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");

                if (data[0].equals(username)) {
                    return true;
                }
            }
        } catch (Exception e) {}
        return false;
    }
}
