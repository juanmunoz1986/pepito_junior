package Logica;

import java.util.Random;

/**
 * Lógica de negocio pura (POJO).
 * Ya no depende de RMI, ni hereda de UnicastRemoteObject.
 * Es una clase normal de Java que hace cálculos.
 */
public class SalariosLogic {

    private double[][] matrizSalarios;
    private double[] totalPorEmpleado;
    private double[] promedioPorMes;
    private double totalMatriz;

    public SalariosLogic() {
        // Constructor vacío
    }

    public void llenarMatrizSalarios(int numEmpleados, int numMeses) {
        if (numEmpleados <= 0 || numMeses <= 0) {
            throw new IllegalArgumentException("Dimensiones deben ser positivas");
        }

        // 1. Llenar matriz
        matrizSalarios = new double[numEmpleados][numMeses];
        Random r = new Random();
        for (int i = 0; i < numEmpleados; i++) {
            for (int j = 0; j < numMeses; j++) {
                matrizSalarios[i][j] = 1000 + r.nextDouble() * 4000;
            }
        }

        // 2. Calcular total por empleado
        totalPorEmpleado = new double[numEmpleados];
        for (int i = 0; i < numEmpleados; i++) {
            double suma = 0;
            for (int j = 0; j < numMeses; j++) {
                suma += matrizSalarios[i][j];
            }
            totalPorEmpleado[i] = suma;
        }

        // 3. Calcular promedio por mes
        promedioPorMes = new double[numMeses];
        for (int j = 0; j < numMeses; j++) {
            double suma = 0;
            for (int i = 0; i < numEmpleados; i++) {
                suma += matrizSalarios[i][j];
            }
            promedioPorMes[j] = (numEmpleados > 0) ? (suma / numEmpleados) : 0;
        }

        // 4. Calcular total global
        totalMatriz = 0;
        for (double val : totalPorEmpleado) {
            totalMatriz += val;
        }
    }

    public double[] getTotalPorEmpleado() {
        return totalPorEmpleado == null ? new double[0] : totalPorEmpleado;
    }

    public double[] getPromedioPorMes() {
        return promedioPorMes == null ? new double[0] : promedioPorMes;
    }

    public double getTotalMatriz() {
        return totalMatriz;
    }
}
