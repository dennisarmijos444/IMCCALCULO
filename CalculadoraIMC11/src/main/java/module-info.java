module calculadoraimc {
    requires javafx.controls;
    requires javafx.fxml;

    opens calculadoraimc.controller.interfaz to javafx.fxml;
    exports calculadoraimc;
    exports calculadoraimc.controller.interfaz;
}
