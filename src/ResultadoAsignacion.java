import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class ResultadoAsignacion {
    private boolean exito;
    private Asignacion[] asignaciones;
    private int n;

    public ResultadoAsignacion(boolean exito, Asignacion[] asignaciones, int n) {
        this.exito = exito;
        this.asignaciones = asignaciones;
        this.n = n;
    }

    public boolean tieneExito() {
        return exito;
    }

    /**
     * Muestra el resultado por pantalla
     */
    public void mostrarPorPantalla() {
        if (!exito) {
            System.out.println("0");
        } else {
            for (int i = 1; i <= n; i++) {
                System.out.println(asignaciones[i]);
            }
        }
    }

    /**
     * Guarda el resultado en un fichero
     * @param nombreFichero nombre del fichero de salida
     * @throws IOException si hay error al escribir
     */
    public void guardarEnFichero(String nombreFichero) throws IOException {
        PrintWriter pw = null;

        try {
            pw = new PrintWriter(new FileWriter(nombreFichero));

            if (!exito) {
                pw.println("0");
            } else {
                for (int i = 1; i <= n; i++) {
                    pw.println(asignaciones[i]);
                }
            }

        } finally {
            if (pw != null) {
                pw.close();
            }
        }
    }

    @Override
    public String toString() {
        if (!exito) {
            return "Sin solución";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Asignaciones encontradas:\n");
        for (int i = 1; i <= n; i++) {
            sb.append("  ").append(asignaciones[i]).append("\n");
        }
        return sb.toString();
    }
}
