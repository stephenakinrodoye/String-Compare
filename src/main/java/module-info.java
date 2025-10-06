module com.example.stringcompareapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.stringcompareapp to javafx.fxml;
    exports com.example.stringcompareapp;
}