package org.example.studentregistration;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Profile {

    private static Student studentData = new Student("John Shrestha", "john@gmail.com", "Computer Science", "Semester 4");

    public static void show(Stage primaryStage) {
        Label nameLabel = new Label("Name:");
        TextField nameField = new TextField(studentData.getName());

        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField(studentData.getEmail());

        Label programLabel = new Label("Program:");
        TextField programField = new TextField(studentData.getProgram());

        Label semesterLabel = new Label("Semester:");
        TextField semesterField = new TextField(studentData.getSemester());

        Button saveBtn = new Button("Save");
        Button backBtn = new Button("Back");

        saveBtn.setOnAction(e -> {
            studentData.setName(nameField.getText());
            studentData.setEmail(emailField.getText());
            studentData.setProgram(programField.getText());
            studentData.setSemester(semesterField.getText());

            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Profile saved successfully!");
            alert.showAndWait();
        });

        backBtn.setOnAction(e -> {
            Dashboard.show(primaryStage, studentData.getName());
        });

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setVgap(10);
        grid.setHgap(10);
        grid.setAlignment(Pos.CENTER);

        grid.add(nameLabel, 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(emailLabel, 0, 1);
        grid.add(emailField, 1, 1);
        grid.add(programLabel, 0, 2);
        grid.add(programField, 1, 2);
        grid.add(semesterLabel, 0, 3);
        grid.add(semesterField, 1, 3);
        grid.add(saveBtn, 0, 4);
        grid.add(backBtn, 1, 4);

        Scene scene = new Scene(grid, 400, 300);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Student Profile");
    }
}
