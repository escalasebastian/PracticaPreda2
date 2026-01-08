import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public class PracticaPreda2 {

    public static void main(String[] args) {
        boolean traza = false;
        String ficheroEntrada = null;
        String ficheroSalida = null;

        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("-t")) {
                traza = true;
            } else if (args[i].equals("-h")) {
                mostrarAyuda();
                return;
            } else if (ficheroEntrada == null) {
                ficheroEntrada = args[i];
            } else if (ficheroSalida == null) {
                ficheroSalida = args[i];
            }
        }

        if (!validarFicheros(ficheroEntrada, ficheroSalida)) {
            return;
        }

        ejecutarAsignacion(traza, ficheroEntrada, ficheroSalida);
    }

    private static void ejecutarAsignacion(boolean traza, String ficheroEntrada, String ficheroSalida) {
        try {
            // Leer datos de entrada
            DatosEntrada datos = LectorEntrada.leer(ficheroEntrada);

            if (!validarDatos(datos)) {
                return;
            }

            // Crear escuela y resolver
            Escuela escuela = new Escuela(datos.getN());
            SolverBacktracking solver = new SolverBacktracking(escuela, traza);
            ResultadoAsignacion resultado = solver.resolver();

            // Guardar o mostrar resultado
            if (ficheroSalida != null) {
                resultado.guardarEnFichero(ficheroSalida);
                System.out.println("Solución guardada en: " + ficheroSalida);
            } else {
                resultado.mostrarPorPantalla();
            }

        } catch (FileNotFoundException e) {
            System.err.println("Error: No se encontró el fichero " + ficheroEntrada);
        } catch (IOException e) {
            System.err.println("Error al leer/escribir fichero: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static boolean validarDatos(DatosEntrada datos) {
        if (datos.getN() <= 0) {
            System.err.println("Error: El número de cursos debe ser positivo");
            System.err.println("  n=" + datos.getN());
            return false;
        }

        if (datos.getN() < 2) {
            System.err.println("Error: El número de cursos debe ser al menos 2");
            System.err.println("  n=" + datos.getN());
            return false;
        }

        if (datos.getN() > 50) {
            System.err.println("Error: El número de cursos es muy grande (máximo 50)");
            System.err.println("  n=" + datos.getN());
            return false;
        }

        return true;
    }

    private static boolean validarFicheros(String ficheroEntrada, String ficheroSalida) {
        if (ficheroEntrada == null) {
            System.err.println("Error: Debe especificar un fichero de entrada");
            mostrarAyuda();
            return false;
        }

        // Si hay fichero de salida, comprobar que NO existe
        if (ficheroSalida != null) {
            File f = new File(ficheroSalida);
            if (f.exists()) {
                System.err.println("Error: El fichero de salida '" + ficheroSalida + "' ya existe");
                return false;
            }
        }

        return true;
    }

    private static void mostrarAyuda() {
        System.out.println("SINTAXIS: asignacionCursos [-t][-h] [fichero entrada] [fichero salida]");
        System.out.println("  -t                  Traza cada paso");
        System.out.println("  -h                  Muestra esta ayuda");
        System.out.println("  [fichero entrada]   Valor de n");
        System.out.println("  [fichero salida]    Lista de curso y profesor asignado");
    }
}