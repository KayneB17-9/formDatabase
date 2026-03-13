module com.example.formdatabase {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.formdatabase to javafx.fxml;
    exports com.example.formdatabase;
}