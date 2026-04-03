module com.example.javafx_act {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;
    requires javafx.base;

    opens com.example.javafx_act to javafx.fxml;
    exports com.example.javafx_act;
}