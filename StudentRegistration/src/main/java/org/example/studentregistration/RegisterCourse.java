package org.example.studentregistration;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class RegisterCourse {

    private static final String[] COURSES = {
            "Java", "DBMS", "Python", "Data Structures", "Operating Systems"
    };

    private static List<String> registeredCourses = new ArrayList<>();

    public static List<String> getRegisteredCourses() {
        return registeredCourses;
    }

    public static void show(Stage primaryStage) {
        Label title = new Label("Select Courses to Register");
        title.setFont(Font.font("Segoe UI", 24));
        title.setTextFill(Color.web("#34495e"));

        VBox coursesBox = new VBox(12);
        List<CheckBox> courseCheckboxes = new ArrayList<>();
        for (String c : COURSES) {
            CheckBox cb = new CheckBox(c);
            cb.setFont(Font.font("Segoe UI", 16));
            if (registeredCourses.contains(c)) cb.setSelected(true);
            courseCheckboxes.add(cb);
            coursesBox.getChildren().add(cb);
        }

        Button registerBtn = createButton("Register");
        Button backBtn = createButton("Back");

        registerBtn.setOnAction(e -> {
            registeredCourses.clear();
            for (CheckBox cb : courseCheckboxes) {
                if (cb.isSelected()) registeredCourses.add(cb.getText());
            }
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Courses registered successfully!");
            alert.showAndWait();
        });

        backBtn.setOnAction(e -> Dashboard.show(primaryStage, "Student"));

        HBox buttonBox = new HBox(20, registerBtn, backBtn);
        buttonBox.setAlignment(Pos.CENTER);

        VBox root = new VBox(30, title, coursesBox, buttonBox);
        root.setPadding(new Insets(35));
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-background-color: #ecf0f1; -fx-background-radius: 12;");

        Scene scene = new Scene(root, 450, 500);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Register Courses");
        primaryStage.centerOnScreen();
    }

    private static Button createButton(String text) {
        Button btn = new Button(text);
        btn.setPrefWidth(140);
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
