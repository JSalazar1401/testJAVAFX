module com.ejemplo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    opens com.ejemplo to javafx.fxml;
    opens com.ejemplo.controllers to javafx.fxml;
    opens com.ejemplo.models to javafx.base;
    exports com.ejemplo;
}
