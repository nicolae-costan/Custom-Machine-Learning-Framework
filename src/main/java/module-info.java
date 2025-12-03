module Ml.project {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    opens org.example.gui  to javafx.fxml;

    exports org.example;
}