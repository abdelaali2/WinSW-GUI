module com.ibrahim.winswgui {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;

    opens com.ibrahim.winswgui to javafx.fxml;
    exports com.ibrahim.winswgui;
}