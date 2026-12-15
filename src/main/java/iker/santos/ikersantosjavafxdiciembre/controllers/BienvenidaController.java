package iker.santos.ikersantosjavafxdiciembre.controllers;

import iker.santos.ikersantosjavafxdiciembre.navigation.NavigationAware;
import iker.santos.ikersantosjavafxdiciembre.navigation.NavigationManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.util.Objects;

public class BienvenidaController implements NavigationAware {

    @FXML
    private Label lblUsuario;
    private NavigationManager navigationManager;

    @Override
    public void setNavigationManager(NavigationManager manager) {
        this.navigationManager = Objects.requireNonNull(manager);
    }

    @FXML
    private void initialize() {
        lblUsuario.setText("Bienvenido, Iker");
    }
}
