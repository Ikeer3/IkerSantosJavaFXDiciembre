module iker.santos.ikersantosjavafxdiciembre {
    requires javafx.controls;
    requires javafx.fxml;


    opens iker.santos.ikersantosjavafxdiciembre to javafx.fxml;
    opens iker.santos.ikersantosjavafxdiciembre.controllers to javafx.fxml;

    exports iker.santos.ikersantosjavafxdiciembre;
    exports iker.santos.ikersantosjavafxdiciembre.navigation;
}