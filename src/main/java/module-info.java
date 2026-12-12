module dev.rampmaster.examen_sara_quitral {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;
    requires java.sql;
    requires javafx.media;

    opens dev.rampmaster.examen_sara_quitral to com.google.gson;

    exports dev.rampmaster.examen_sara_quitral;
    exports dev.rampmaster.examen_sara_quitral.model;
    exports dev.rampmaster.examen_sara_quitral.controller;}