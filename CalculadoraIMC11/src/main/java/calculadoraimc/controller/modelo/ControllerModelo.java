package calculadoraimc.controller.modelo;

import calculadoraimc.modelo.implementation.IMCDAOImpl;
import calculadoraimc.modelo.interfaz.IMCDAO;
import calculadoraimc.modelo.objeto.IMC;

public class ControllerModelo {

    private final IMCDAO imcDAO = new IMCDAOImpl();

    public double calcularIMC(double peso, double estatura) {
        IMC imc = new IMC(peso, estatura);
        return imcDAO.calcular(imc);
    }

    public String clasificar(double resultado) {
        if (resultado < 18.5) {
            return "Bajo peso";
        } else if (resultado < 25.0) {
            return "Peso normal";
        } else if (resultado < 30.0) {
            return "Sobrepeso";
        } else {
            return "Obesidad";
        }
    }
}
