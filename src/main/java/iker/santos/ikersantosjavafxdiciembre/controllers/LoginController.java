package iker.santos.ikersantosjavafxdiciembre.controllers;

import iker.santos.ikersantosjavafxdiciembre.navigation.NavigationAware;
import iker.santos.ikersantosjavafxdiciembre.navigation.NavigationManager;
import iker.santos.ikersantosjavafxdiciembre.navigation.ViewType;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.util.Objects;

public class LoginController implements NavigationAware {

    @FXML
    private TextField txtUsuario;
    @FXML
    private PasswordField pfPassword;
    @FXML
    private Button btnEntrar;
    private NavigationManager navigationManager;

    @Override
    public void setNavigationManager(NavigationManager manager) {
        this.navigationManager = Objects.requireNonNull(manager);
    }

    @FXML
    private void initialize() {
        txtUsuario.textProperty().addListener((observable, valorAntiguo, valorNuevo) -> {
            validaciones();
        });

        pfPassword.textProperty().addListener((observable, valorAntiguo, valorNuevo) -> {
            validaciones();
        });
    }

    public void validaciones() {
        String usuarioValido = txtUsuario.getText();
        String passwordValido = pfPassword.getText();

        if (usuarioValido.equals("Iker") && passwordValido.equals("12345678")) {
            btnEntrar.setDisable(false);
        }
    }

    public void irABienvenida() {
        navigationManager.navegarA(ViewType.BIENVENIDA);
    }
}
