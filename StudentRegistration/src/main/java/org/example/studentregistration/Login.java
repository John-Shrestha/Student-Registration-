package org.example.studentregistration;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Login {

    public static void show(Stage primaryStage) {
        Label title = new Label("Student Course Registration");
        title.setFont(Font.font("Segoe UI", 28));
        title.setTextFill(Color.web("#2c3e50"));

        Label usernameLabel = new Label("Username:");
        usernameLabel.setFont(Font.font("Segoe UI", 16));

        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter username");

        Label passwordLabel = new Label("Password:");
        passwordLabel.setFont(Font.font("Segoe UI", 16));

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");

        Label messageLabel = new Label();
        messageLabel.setTextFill(Color.web("#e74c3c")); // red error text

        Button loginBtn = new Button("Login");
        styleButton(loginBtn);

        loginBtn.setOnAction(e -> {
            String user = usernameField.getText();
            String pass = passwordField.getText();

            if (user.equals("student") && pass.equals("1234")) {
                Dashboard.show(primaryStage, user);
            } else {
                messageLabel.setText("Invalid username or password.");
            }
        });

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(40));
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setAlignment(Pos.CENTER);
        grid.setStyle("-fx-background-color: #ecf0f1; -fx-background-radius: 10;");

        grid.add(title, 0, 0, 2, 1);
        GridPane.setHalignment(title, HPos.CENTER);

        grid.add(usernameLabel, 0, 1);
        grid.add(usernameField, 1, 1);

        grid.add(passwordLabel, 0, 2);
        grid.add(passwordField, 1, 2);

        grid.add(loginBtn, 1, 3);
        GridPane.setHalignment(loginBtn, HPos.RIGHT);

        grid.add(messageLabel, 0, 4, 2, 1);
        GridPane.setHalignment(messageLabel, HPos.CENTER);

        Scene scene = new Scene(grid, 420, 320);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Login");
        primaryStage.centerOnScreen();
    }

    private static void styleButton(Button btn) {
        btn.setFont(Font.font("Segoe UI", 16));
        btn.setTextFill(Color.WHITE);
        btn.setStyle(
                "-fx-background-color: #2980b9;" +
                        "-fx-background-radius: 25;" +
                        "-fx-cursor: hand;"
        );
        DropShadow shadow = new DropShadow(10, Color.web("#3498db"));

        btn.setOnMouseEntered(e -> {
            btn.setStyle("-fx-background-color: #3498db; -fx-background-radius: 25;");
            btn.setEffect(shadow);
        });
        btn.setOnMouseExited(e -> {
            btn.setStyle("-fx-background-color: #2980b9; -fx-background-radius: 25;");
            btn.setEffect(null);
        });
    }
}
