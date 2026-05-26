module com.leydisystems.proyectoarchivos {

    requires javafx.controls;
    requires javafx.fxml;

    opens com.leydisystems.proyectoarchivos to javafx.fxml;

    opens com.leydisystems.proyectoarchivos.controller to javafx.fxml;

    opens com.leydisystems.proyectoarchivos.clases to javafx.base;

    exports com.leydisystems.proyectoarchivos;

    exports com.leydisystems.proyectoarchivos.controller;

    exports com.leydisystems.proyectoarchivos.clases;
}