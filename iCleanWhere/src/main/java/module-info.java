module com.example.icleanwhere {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.icleanwhere to javafx.fxml;
    exports com.example.icleanwhere;
}