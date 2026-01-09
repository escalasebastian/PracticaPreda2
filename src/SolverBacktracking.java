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

    public ResultadoAsignacion resolver() {
        if (traza) {
            System.out.println("--- Iniciando busqueda con vuelta atras ---");
            System.out.println("Numero de cursos: " + escuela.getN());
            System.out.println();
        }

        algoritmo(1); // Iniciar búsqueda desde el curso 1

        if (traza) {
            System.out.println("\n--- Fin de la busqueda ---");
            System.out.println("Numero total de intentos: " + intentos);
            System.out.println("Solución encontrada: " + (exito ? "Si" : "No"));
        }

        return new ResultadoAsignacion(exito, escuela.getAsignaciones(), escuela.getN());
    }

    private void algoritmo(int k) { // Vuelta atras
        int n = escuela.getN();

        for (int aula = 1; aula <= n && !exito; aula++) {

            // k es el curso actual a asignar (de 1 a n)
            // Verificar si el aula está libre y es válida para el curso k
            if (escuela.aulaDisponible(aula) && escuela.aulaValida(aula, k)) {

                for (int prof = 1; prof <= n && !exito; prof++) {

                    if (escuela.profesorDisponible(prof) && escuela.profesorEspecializado(prof, k)) {

                        intentos++;

                        if (traza) {
                            System.out.println("Intento " + intentos + ": Curso " + k +
                                    " -> Aula " + aula + ", Profesor " + prof);
                        }

                        escuela.asignar(k, aula, prof);

                        if (k == n) { // Verificar si es solución completa
                            exito = true;
                            if (traza) {
                                System.out.println("--- Solucion encontrada ---");
                            }
                        } else {
                            algoritmo(k + 1); // Continuar con el siguiente curso
                        }

                        if (!exito) { // Si sale de la recursividad y no hay exito entra aqui
                            escuela.liberar(k);

                            if (traza) {
                                System.out.println(" (X) Deshaciendo Curso " + k +
                                        " (Aula " + aula + ", Profesor " + prof + ")");
                            }
                        }
                    }
                }
            }
        }
    }
}