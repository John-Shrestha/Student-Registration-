package org.example.studentregistration;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Dashboard {

    public static void show(Stage primaryStage, String username) {
        Label welcome = new Label("Welcome, " + username + "!");
        welcome.setFont(Font.font("Segoe UI", 26));
        welcome.setTextFill(Color.web("#34495e"));

        Button profileBtn = createButton("Profile");
        Button registerCourseBtn = createButton("Register Course");
        Button viewCoursesBtn = createButton("View Registered Courses");
        Button logoutBtn = createButton("Logout");
        Button exitBtn = createButton("Exit");

        profileBtn.setOnAction(e -> Profile.show(primaryStage));
        registerCourseBtn.setOnAction(e -> RegisterCourse.show(primaryStage));
        viewCoursesBtn.setOnAction(e -> ViewRegisteredCourses.show(primaryStage));
        logoutBtn.setOnAction(e -> Login.show(primaryStage));
        exitBtn.setOnAction(e -> {
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to exit?", ButtonType.YES, ButtonType.NO);
            confirm.showAndWait().ifPresent(resp -> {
                if (resp == ButtonType.YES) primaryStage.close();
            });
        });

        VBox buttonsBox = new VBox(18, profileBtn, registerCourseBtn, viewCoursesBtn, logoutBtn, exitBtn);
        buttonsBox.setAlignment(Pos.CENTER);
        buttonsBox.setPadding(new Insets(10));

        VBox root = new VBox(40, welcome, buttonsBox);
        root.setPadding(new Insets(40));
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-background-color: #ecf0f1; -fx-background-radius: 12;");

        Scene scene = new Scene(root, 450, 450);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Dashboard");
        primaryStage.centerOnScreen();
    }

    private static Button createButton(String text) {
        Button btn = new Button(text);
        btn.setPrefWidth(260);
        btn.setFont(Font.font("Segoe UI", 18));
        btn.setTextFill(Color.WHITE);
        btn.setStyle(
                "-fx-background-color: #27ae60;" +
                        "-fx-background-radius: 30;" +
                        "-fx-cursor: hand;"
        );
        DropShadow shadow = new DropShadow(12, Color.web("#2ecc71"));

        btn.setOnMouseEntered(e -> {
            btn.setStyle("-fx-background-color: #2ecc71; -fx-background-radius: 30;");
            btn.setEffect(shadow);
        });
        btn.setOnMouseExited(e -> {
            btn.setStyle("-fx-background-color: #27ae60; -fx-background-radius: 30;");
            btn.setEffect(null);
        });
        return btn;
    }
}
