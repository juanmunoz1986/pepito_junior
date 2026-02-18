package Client;

import api.ISalariosService;
import api.ResultadoSalarios;

import java.io.*;
import java.net.*;

/**
 * Stub que implementa ISalariosService y usa sockets por debajo.
 */
public class SalariosServiceStub implements ISalariosService {

    private final String host;
    private final int puerto;

    public SalariosServiceStub(String host, int puerto) {
        this.host = host;
        this.puerto = puerto;
    }

    @Override
    public ResultadoSalarios calcular(int numEmpleados, int numMeses) {
        try (Socket socket = new Socket(host, puerto);
             PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            salida.println(numEmpleados + "," + numMeses);
            String linea = entrada.readLine();
            return ResultadoSalarios.fromJson(linea);
        } catch (IOException e) {
            return new ResultadoSalarios("Error de conexión: " + e.getMessage());
        }
    }
}
