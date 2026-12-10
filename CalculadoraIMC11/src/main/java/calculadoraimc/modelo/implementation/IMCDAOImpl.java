package calculadoraimc.modelo.implementation;

import calculadoraimc.modelo.interfaz.IMCDAO;
import calculadoraimc.modelo.objeto.IMC;

public class IMCDAOImpl implements IMCDAO {

    @Override
    public double calcular(IMC imc) {
        return imc.getPeso() / (imc.getEstatura() * imc.getEstatura());
    }
}
