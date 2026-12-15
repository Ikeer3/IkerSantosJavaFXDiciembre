package iker.santos.ikersantosjavafxdiciembre.navigation;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URL;
import java.util.Objects;

public class NavigationManager {

    private final BorderPane layoutPrincipal;

    public NavigationManager(BorderPane layoutPrincipal) {
        this.layoutPrincipal = Objects.requireNonNull(layoutPrincipal);
    }

    public void navegarA(ViewType destino) {
        Objects.requireNonNull(destino, "El destino no puede ser null");

        URL ubicacion = NavigationManager.class.getResource(destino.getRutaFXML());
        if (ubicacion == null) {
            throw new IllegalStateException("Error al encontrar la ruta " + destino.getRutaFXML());
        }

        FXMLLoader loader = new FXMLLoader(ubicacion);
        final Parent nuevaVista;
        try {
            nuevaVista = loader.load();
        } catch (IOException ex) {
            throw new UncheckedIOException("Error al cargar " + destino.getRutaFXML(), ex);
        }

        Object controlador = loader.getController();
        if (controlador instanceof NavigationAware navegable) {
            navegable.setNavigationManager(this);
        }

        layoutPrincipal.setCenter(nuevaVista);
    }
}
