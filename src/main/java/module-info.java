module com.savera {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.savera to javafx.fxml;
    exports com.savera;
}
