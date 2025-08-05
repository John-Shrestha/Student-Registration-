package org.example.studentregistration;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class ViewRegisteredCourses {

    public static void show(Stage primaryStage) {
        var registered = RegisterCourse.getRegisteredCourses();

        Label title = new Label("Your Registered Courses");
        title.setFont(Font.font("Segoe UI", 24));
        title.setTextFill(Color.web("#34495e"));

        ListView<String> listView = new ListView<>();
        listView.getItems().addAll(registered);
        listView.setPrefHeight(320);
        listView.setStyle("-fx-font-size: 16px;");

        Button backBtn = createButton("Back");
        backBtn.setOnAction(e -> Dashboard.show(primaryStage, "Student"));

        VBox root = new VBox(25, title, listView, backBtn);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #ecf0f1; -fx-background-radius: 12;");
        root.setPrefWidth(400);

        Scene scene = new Scene(root, 420, 450);
        primaryStage.setScene(scene);
        primaryStage.setTitle("View Registered Courses");
        primaryStage.centerOnScreen();
    }

    private static Button createButton(String text) {
        Button btn = new Button(text);
        btn.setPrefWidth(130);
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
        return btn;
    }
}
