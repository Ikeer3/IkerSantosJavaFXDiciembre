package iker.santos.ikersantosjavafxdiciembre.controllers;

import iker.santos.ikersantosjavafxdiciembre.navigation.NavigationAware;
import iker.santos.ikersantosjavafxdiciembre.navigation.NavigationManager;
import iker.santos.ikersantosjavafxdiciembre.navigation.ViewType;

import java.util.Objects;

public class LoginController implements NavigationAware {

    private NavigationManager navigationManager;

    @Override
    public void setNavigationManager(NavigationManager manager) {
        this.navigationManager = Objects.requireNonNull(manager);
    }

    public void irABienvenida() {
        navigationManager.navegarA(ViewType.BIENVENIDA);
    }
}
