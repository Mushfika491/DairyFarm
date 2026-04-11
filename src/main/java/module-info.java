

module com.example.dairyfarm {

    requires javafx.controls;
    requires javafx.fxml;

    requires javafx.graphics;

    requires java.desktop;



//    opens com.example.dairyfarm to javafx.fxml;
    exports com.example.dairyfarm;


    exports com.example.dairyfarm.Mushfika.DairyFarmer;


    opens com.example.dairyfarm.Mushfika.DairyFarmer to javafx.fxml, javafx.base;
    opens com.example.dairyfarm.Mushfika.OperationManager to javafx.fxml, javafx.base;
    opens com.example.dairyfarm.Fatin to javafx.fxml, javafx.base;
    opens com.example.dairyfarm.Nazia.InventoryManager to javafx.fxml, javafx.base;
    opens com.example.dairyfarm.Nazia.Retailer to javafx.fxml, javafx.base;
    opens com.example.dairyfarm.Sinthia.Accountant to javafx.fxml, javafx.base;
    opens com.example.dairyfarm.Sinthia.QualityControlOfficer to javafx.fxml, javafx.base;

    opens com.example.dairyfarm.Mushfika to javafx.base, javafx.fxml;

    opens com.example.dairyfarm.Sinthia to javafx.base, javafx.fxml;

    






}