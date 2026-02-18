package Client;

import api.ISalariosService;
import api.ResultadoSalarios;

import java.io.*;
import java.net.*;

/**
 * Cliente Java para Pepito Junior (Sockets).
 * Usa ISalariosService mediante SalariosServiceStub y muestra ResultadoSalarios.
 */
public class SocketClient {

    public static void main(String[] args) {
        String host = "127.0.0.1";
        int puerto = 5000;

        try (BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.println("=== Cliente Java para Pepito Junior (Sockets) ===");

            System.out.print("Ingrese número de empleados: ");
            String empsStr = teclado.readLine();
            System.out.print("Ingrese número de meses: ");
            String mesesStr = teclado.readLine();

            int emps;
            int meses;
            try {
                emps = Integer.parseInt(empsStr.trim());
                meses = Integer.parseInt(mesesStr.trim());
            } catch (NumberFormatException e) {
                System.err.println("Error: Ingrese números enteros válidos.");
                return;
            }

            ISalariosService servicio = new SalariosServiceStub(host, puerto);
            ResultadoSalarios r = servicio.calcular(emps, meses);

            if (r.isOk()) {
                System.out.println("\n--- Resultados del Servidor ---");
                System.out.printf("Total global: %.2f%n", r.getTotalGlobal());
                System.out.println("\nTotal por empleado:");
                for (int i = 0; i < r.getPorEmpleado().length; i++) {
                    System.out.printf("  Empleado %d: %.2f%n", i + 1, r.getPorEmpleado()[i]);
                }
                System.out.println("\nPromedio por mes:");
                for (int j = 0; j < r.getPromedioMes().length; j++) {
                    System.out.printf("  Mes %d: %.2f%n", j + 1, r.getPromedioMes()[j]);
                }
            } else {
                System.err.println("Error del servidor: " + r.getMensaje());
            }

        } catch (ConnectException e) {
            System.err.println("Error: No se pudo conectar al servidor en " + host + ":" + puerto);
            System.err.println("Asegúrate de ejecutar primero 'Server.SocketServer'.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
