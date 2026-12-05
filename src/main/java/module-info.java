module cl.duoc.evaluaciontransversalmaira {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires net.synedra.validatorfx;

    opens cl.duoc.evaluaciontransversalmaira to javafx.fxml;
    exports cl.duoc.evaluaciontransversalmaira;
}