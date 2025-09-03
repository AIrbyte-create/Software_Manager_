module com.example.software_manager {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.software_manager to javafx.fxml;
    exports com.example.software_manager;
    exports com.example.software_manager.pojos;
    opens com.example.software_manager.pojos to javafx.fxml;
}