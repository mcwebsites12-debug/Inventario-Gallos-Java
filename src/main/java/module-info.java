module com.example.demoappgal {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.demoappgal to javafx.fxml;
    exports com.example.demoappgal;
}