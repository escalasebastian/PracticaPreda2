public class SolverBacktracking {

    private Escuela escuela;
    private boolean traza;
    private boolean exito;
    private int intentos;

    public SolverBacktracking(Escuela escuela, boolean traza) {
        this.escuela = escuela;
        this.traza = traza;
        this.exito = false;
        this.intentos = 0;
    }

    /**
     * Método público para resolver el problema
     * @return ResultadoAsignacion con la solución o sin solución
     */
    public ResultadoAsignacion resolver() {
        if (traza) {
            System.out.println("=== INICIANDO BÚSQUEDA CON BACKTRACKING ===");
            System.out.println("Número de cursos: " + escuela.getN());
            System.out.println();
        }

        // Iniciar búsqueda desde el curso 1
        algoritmo(1);

        if (traza) {
            System.out.println("\n=== FIN DE LA BÚSQUEDA ===");
            System.out.println("Total de intentos: " + intentos);
            System.out.println("Solución encontrada: " + (exito ? "SÍ" : "NO"));
        }

        return new ResultadoAsignacion(exito, escuela.getAsignaciones(), escuela.getN());
    }

    /**
     * Algoritmo recursivo de Vuelta Atrás
     * @param k curso actual a asignar (de 1 a n)
     */
    private void algoritmo(int k) {
        int n = escuela.getN();

        // Probar cada aula
        for (int aula = 1; aula <= n && !exito; aula++) {

            // Verificar si el aula está libre y es válida para el curso k
            if (escuela.aulaDisponible(aula) && escuela.aulaValida(aula, k)) {

                // Probar cada profesor
                for (int prof = 1; prof <= n && !exito; prof++) {

                    // Verificar si el profesor está libre y especializado
                    if (escuela.profesorDisponible(prof) &&
                            escuela.profesorEspecializado(prof, k)) {

                        intentos++;

                        if (traza) {
                            System.out.println("Intento " + intentos + ": Curso " + k +
                                    " -> Aula " + aula + ", Profesor " + prof);
                        }

                        // ASIGNAR
                        escuela.asignar(k, aula, prof);

                        // Verificar si es solución completa
                        if (k == n) {
                            // ¡SOLUCIÓN ENCONTRADA!
                            exito = true;
                            if (traza) {
                                System.out.println("*** ¡SOLUCIÓN ENCONTRADA! ***");
                            }
                        } else {
                            // Continuar con el siguiente curso
                            algoritmo(k + 1);
                        }

                        // BACKTRACKING: Deshacer si no llevó a solución
                        if (!exito) {
                            escuela.liberar(k);

                            if (traza) {
                                System.out.println("  Backtrack: Deshaciendo Curso " + k +
                                        " (Aula " + aula + ", Profesor " + prof + ")");
                            }
                        }
                    }
                }
            }
        }
    }
}