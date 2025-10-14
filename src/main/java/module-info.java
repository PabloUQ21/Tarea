module co.edu.uniquindio.tareas {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;

    opens co.edu.uniquindio.tareas to javafx.fxml;
    exports co.edu.uniquindio.tareas.controller;
    opens co.edu.uniquindio.tareas.controller to javafx.fxml;
    exports co.edu.uniquindio.tareas.model;
    opens co.edu.uniquindio.tareas.model to javafx.fxml;
    exports co.edu.uniquindio.tareas;

}
