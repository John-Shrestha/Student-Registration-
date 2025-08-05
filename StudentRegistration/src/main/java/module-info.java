module org.example.studentregistration {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.studentregistration to javafx.fxml;
    exports org.example.studentregistration;
}