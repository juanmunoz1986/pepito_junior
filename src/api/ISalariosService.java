package api;

/**
 * Contrato del servicio de cálculo de salarios.
 * Implementado en el servidor (lógica real) y en el cliente (stub sobre sockets).
 */
public interface ISalariosService {

    /**
     * Calcula matriz de salarios y totales para los empleados y meses indicados.
     *
     * @param numEmpleados número de empleados
     * @param numMeses     número de meses
     * @return resultado con total global, por empleado y promedio por mes (o error en status)
     */
    ResultadoSalarios calcular(int numEmpleados, int numMeses);
}
