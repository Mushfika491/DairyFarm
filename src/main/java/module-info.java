open module com.example.dairyfarm {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


//    opens com.example.dairyfarm to javafx.fxml;
    exports com.example.dairyfarm;
<<<<<<< HEAD
    exports com.example.dairyfarm.Mushfika.DairyFarmer;

    opens com.example.dairyfarm.Mushfika to javafx.base, javafx.fxml;
    opens com.example.dairyfarm.Mushfika.DairyFarmer to javafx.fxml, javafx.base;
    opens com.example.dairyfarm.Mushfika.OperationManager to javafx.fxml, javafx.base;
    opens com.example.dairyfarm.Fatin to javafx.fxml, javafx.base;
=======
//    exports com.example.dairyfarm.Mushfika.DairyFarmer;
//    opens com.example.dairyfarm.Mushfika.DairyFarmer to javafx.fxml, javafx.base;
//    opens com.example.dairyfarm.Mushfika.OperationManager to javafx.fxml, javafx.base;
//    opens com.example.dairyfarm.Fatin.SecurityOfficer to javafx.fxml, javafx.base;
>>>>>>> 5391e7bcb7d3cf92451cd7baa870d2b8145e7841
}