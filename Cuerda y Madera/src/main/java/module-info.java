module com.registro.cuerda_y_madera {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;

    opens com.registro.cuerda_y_madera to javafx.fxml;
    exports com.registro.cuerda_y_madera;
    exports Modelo;
    opens Modelo to javafx.fxml;
    exports Controlador;
    opens Controlador to javafx.fxml;
}