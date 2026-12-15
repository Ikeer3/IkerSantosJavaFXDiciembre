package iker.santos.ikersantosjavafxdiciembre;

import iker.santos.ikersantosjavafxdiciembre.controllers.MainLayoutController;
import iker.santos.ikersantosjavafxdiciembre.navigation.NavigationManager;
import iker.santos.ikersantosjavafxdiciembre.navigation.ViewType;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        URL ubicacion = App.class.getResource("/iker/santos/ikersantosjavafxdiciembre/views/main-layout.fxml");
        if (ubicacion == null) {
            throw new IOException("Erro al encontrar la ruta del main-layout");
        }

        FXMLLoader loader = new FXMLLoader(ubicacion);
        BorderPane layoutPrincipal = loader.load();

        NavigationManager navigationManager = new NavigationManager(layoutPrincipal);

        MainLayoutController controladorMenu = loader.getController();
        controladorMenu.setNavigationManager(navigationManager);

        navigationManager.navegarA(ViewType.LOGIN);

        Scene scene = new Scene(layoutPrincipal, 600, 400);
        stage.setTitle("Examen JavaFX Diciembre");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
