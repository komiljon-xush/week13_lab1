module org.example.week13lab1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.week13lab1 to javafx.fxml;
    exports org.example.week13lab1;
}