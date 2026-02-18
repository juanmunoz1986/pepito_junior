package api;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * DTO con el resultado del cálculo de salarios.
 * Compatible con el formato JSON actual del servidor para no romper el cliente Python.
 */
public class ResultadoSalarios {

    private final String status;
    private final String mensaje;
    private final double totalGlobal;
    private final double[] porEmpleado;
    private final double[] promedioMes;

    /** Constructor para respuesta exitosa. */
    public ResultadoSalarios(double totalGlobal, double[] porEmpleado, double[] promedioMes) {
        this.status = "ok";
        this.mensaje = null;
        this.totalGlobal = totalGlobal;
        this.porEmpleado = porEmpleado != null ? porEmpleado : new double[0];
        this.promedioMes = promedioMes != null ? promedioMes : new double[0];
    }

    /** Constructor para respuesta de error. */
    public ResultadoSalarios(String mensajeError) {
        this.status = "error";
        this.mensaje = mensajeError;
        this.totalGlobal = 0;
        this.porEmpleado = new double[0];
        this.promedioMes = new double[0];
    }

    public String getStatus() {
        return status;
    }

    public String getMensaje() {
        return mensaje;
    }

    public double getTotalGlobal() {
        return totalGlobal;
    }

    public double[] getPorEmpleado() {
        return porEmpleado;
    }

    public double[] getPromedioMes() {
        return promedioMes;
    }

    public boolean isOk() {
        return "ok".equals(status);
    }

    /**
     * Serializa al mismo formato JSON que usa el servidor actual.
     */
    public String toJson() {
        if (!isOk()) {
            return "{\"status\": \"error\", \"mensaje\": \"" + escapeJson(mensaje) + "\"}";
        }
        StringBuilder json = new StringBuilder();
        json.append("{");
        json.append("\"status\": \"ok\", ");
        json.append("\"total_global\": ").append(String.format("%.2f", totalGlobal).replace(',', '.')).append(", ");
        json.append("\"por_empleado\": ").append(Arrays.toString(porEmpleado)).append(", ");
        json.append("\"promedio_mes\": ").append(Arrays.toString(promedioMes));
        json.append("}");
        return json.toString();
    }

    private static String escapeJson(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    /**
     * Parsea el JSON de respuesta del servidor (formato fijo, sin dependencias externas).
     */
    public static ResultadoSalarios fromJson(String json) {
        if (json == null || json.isBlank()) {
            return new ResultadoSalarios("Respuesta vacía del servidor");
        }
        json = json.trim();

        // Detectar status
        if (json.contains("\"status\": \"error\"") || json.contains("\"status\":\"error\"")) {
            Pattern p = Pattern.compile("\"mensaje\"\\s*:\\s*\"([^\"]*)\"");
            Matcher m = p.matcher(json);
            String msg = m.find() ? unescapeJson(m.group(1)) : "Error desconocido";
            return new ResultadoSalarios(msg);
        }

        // status ok: extraer total_global, por_empleado, promedio_mes
        double total = 0;
        double[] porEmp = new double[0];
        double[] promMes = new double[0];

        Pattern totalPat = Pattern.compile("\"total_global\"\\s*:\\s*([\\d.]+)");
        Matcher totalMat = totalPat.matcher(json);
        if (totalMat.find()) {
            total = Double.parseDouble(totalMat.group(1));
        }

        Pattern arrayPat = Pattern.compile("\"por_empleado\"\\s*:\\s*\\[([^]]*)\\]");
        Matcher arrayMat = arrayPat.matcher(json);
        if (arrayMat.find()) {
            porEmp = parseDoubleArray(arrayMat.group(1));
        }

        Pattern promPat = Pattern.compile("\"promedio_mes\"\\s*:\\s*\\[([^]]*)\\]");
        Matcher promMat = promPat.matcher(json);
        if (promMat.find()) {
            promMes = parseDoubleArray(promMat.group(1));
        }

        return new ResultadoSalarios(total, porEmp, promMes);
    }

    private static double[] parseDoubleArray(String s) {
        if (s == null || s.isBlank()) return new double[0];
        String[] parts = s.split(",");
        double[] arr = new double[parts.length];
        for (int i = 0; i < parts.length; i++) {
            arr[i] = Double.parseDouble(parts[i].trim());
        }
        return arr;
    }

    private static String unescapeJson(String s) {
        if (s == null) return "";
        return s.replace("\\\"", "\"").replace("\\\\", "\\");
    }
}
