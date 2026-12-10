package calculadoraimc.controller.interfaz;

import calculadoraimc.controller.modelo.ControllerModelo;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ControllerInterfaz {

    @FXML private TextField campoPeso;
    @FXML private TextField campoEstatura;
    @FXML private Label etiquetaResultado;
    @FXML private Label etiquetaClasificacion;

    private final ControllerModelo controllerModelo = new ControllerModelo();

    @FXML
    private void onCalcularIMC(ActionEvent event) {
        try {
            double peso = leerNumero(campoPeso);
            double estatura = leerNumero(campoEstatura);

            if (peso <= 0 || peso > 500) {
                throw new IllegalArgumentException("El peso debe ser mayor que 0 y no superar 500 kg.");
            }
            if (estatura < 0.5 || estatura > 2.7) {
                throw new IllegalArgumentException("La estatura debe estar entre 0.50 y 2.70 metros.");
            }

            double resultado = controllerModelo.calcularIMC(peso, estatura);
            etiquetaResultado.setText("IMC: " + formatear(resultado));
            etiquetaClasificacion.setText("Clasificación: " + controllerModelo.clasificar(resultado));

        } catch (NumberFormatException e) {
            mostrarError("Ingrese el peso y la estatura usando números válidos.");
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onLimpiarCampos(ActionEvent event) {
        campoPeso.clear();
        campoEstatura.clear();
        etiquetaResultado.setText("Tu IMC aparecerá aquí");
        etiquetaClasificacion.setText("Clasificación: ---");
        campoPeso.requestFocus();
    }

    private double leerNumero(TextField campo) {
        String texto = campo.getText();
        if (texto == null || texto.trim().isEmpty()) {
            throw new NumberFormatException();
        }
        double valor = Double.parseDouble(texto.trim().replace(',', '.'));
        if (!Double.isFinite(valor)) {
            throw new NumberFormatException();
        }
        return valor;
    }

    private String formatear(double valor) {
        DecimalFormat formato = new DecimalFormat("0.00",
                DecimalFormatSymbols.getInstance(Locale.US));
        return formato.format(valor);
    }

    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Datos incorrectos");
        alerta.setHeaderText("No se pudo calcular el IMC");
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
