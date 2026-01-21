module com.example.socketsinterfaz {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.socketsinterfaz to javafx.fxml;
    exports com.example.socketsinterfaz;
}