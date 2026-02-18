package Server;

import api.ISalariosService;
import api.ResultadoSalarios;
import Logica.SalariosServiceImpl;

import java.io.*;
import java.net.*;

/**
 * Servidor de Sockets (TCP) independiente.
 * Escucha en puerto 5000 y delega en ISalariosService; responde con ResultadoSalarios en JSON.
 */
public class SocketServer {

    private static final ISalariosService servicio = new SalariosServiceImpl();

    public static void main(String[] args) {
        int puerto = 5000;
        System.out.println("=== Servidor Pepito Junior (Sockets) ===");
        System.out.println("Esperando conexiones en el puerto " + puerto + "...");

        try (ServerSocket serverSocket = new ServerSocket(puerto)) {
            while (true) {
                try {
                    Socket cliente = serverSocket.accept();
                    System.out.println("Cliente conectado: " + cliente.getInetAddress());

                    new Thread(() -> manejarCliente(cliente)).start();
                } catch (IOException e) {
                    System.err.println("Error aceptando conexión: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("No se pudo iniciar el servidor en puerto " + puerto);
            e.printStackTrace();
        }
    }

    private static void manejarCliente(Socket socket) {
        try (
            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true)
        ) {
            String linea = entrada.readLine();
            if (linea == null) return;

            System.out.println("Recibido: " + linea);
            String[] partes = linea.split(",");

            ResultadoSalarios res;
            if (partes.length == 2) {
                try {
                    int emps = Integer.parseInt(partes[0].trim());
                    int meses = Integer.parseInt(partes[1].trim());
                    res = servicio.calcular(emps, meses);
                } catch (NumberFormatException e) {
                    res = new ResultadoSalarios("Empleados y meses deben ser números enteros.");
                }
            } else {
                res = new ResultadoSalarios("Formato incorrecto. Use: EMPLEADOS,MESES");
            }

            salida.println(res.toJson());

        } catch (Exception e) {
            System.err.println("Error procesando cliente: " + e.getMessage());
        } finally {
            try { socket.close(); } catch (IOException e) {}
        }
    }
}
