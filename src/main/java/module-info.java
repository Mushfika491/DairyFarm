module com.example.dairyfarm {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.dairyfarm to javafx.fxml;
    exports com.example.dairyfarm;
}