package iker.santos.ikersantosjavafxdiciembre.controllers;

import iker.santos.ikersantosjavafxdiciembre.navigation.NavigationManager;
import iker.santos.ikersantosjavafxdiciembre.navigation.ViewType;

import java.util.Objects;

public class MainLayoutController {

    private NavigationManager navigationManager;

    public void setNavigationManager(NavigationManager manager) {
        this.navigationManager = Objects.requireNonNull(manager);
    }

    public void cerrarSesion() {
        navigationManager.navegarA(ViewType.LOGIN);
    }
}
