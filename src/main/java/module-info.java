module com.example.dairyfarm {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens com.example.dairyfarm to javafx.fxml;
    exports com.example.dairyfarm;
    exports com.example.dairyfarm.Mushfika.DairyFarmer;

    opens com.example.dairyfarm.Mushfika.DairyFarmer to javafx.fxml, javafx.base;
    opens com.example.dairyfarm.Mushfika.OperationManager to javafx.fxml, javafx.base;
    opens com.example.dairyfarm.Fatin.SecurityOfficer to javafx.fxml, javafx.base;
    opens com.example.dairyfarm.Nazia.InventoryManager to javafx.fxml, javafx.base;
    opens com.example.dairyfarm.Nazia.Retailer to javafx.fxml, javafx.base;
}