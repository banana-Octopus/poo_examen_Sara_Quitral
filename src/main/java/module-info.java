module dev.rampmaster.examen_sara_quitral {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;

    opens dev.rampmaster.examen_sara_quitral to javafx.fxml;
    exports dev.rampmaster.examen_sara_quitral;
}