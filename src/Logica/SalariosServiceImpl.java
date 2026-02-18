package Logica;

import api.ISalariosService;
import api.ResultadoSalarios;

/**
 * Implementación del servicio de salarios que delega en SalariosLogic.
 */
public class SalariosServiceImpl implements ISalariosService {

    @Override
    public ResultadoSalarios calcular(int numEmpleados, int numMeses) {
        try {
            SalariosLogic logica = new SalariosLogic();
            logica.llenarMatrizSalarios(numEmpleados, numMeses);
            return new ResultadoSalarios(
                logica.getTotalMatriz(),
                logica.getTotalPorEmpleado(),
                logica.getPromedioPorMes()
            );
        } catch (IllegalArgumentException e) {
            return new ResultadoSalarios(e.getMessage());
        }
    }
}
