module com.taskmanager {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.taskmanager.controller to javafx.fxml;

    exports com.taskmanager;
    exports com.taskmanager.model;
}