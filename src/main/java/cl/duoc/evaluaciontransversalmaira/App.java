package cl.duoc.evaluaciontransversalmaira;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("view/main-view.fmxl"));
        Scene scene = new Scene(loader.load());
        stage.setTitle("Servicios Digitales - Préstamo de componentes");
        stage.setScene(scene);
        stage.show();
    }
}
