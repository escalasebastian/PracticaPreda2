import java.util.Random;

public class Escuela {
    private int n;                      // número de cursos/aulas/profesores
    private Asignacion[] asignaciones;  // asignaciones realizadas
    private boolean[] aulasAsignadas;   // control de aulas ocupadas
    private boolean[] profesAsignados;  // control de profesores ocupados
    private Random random;              // generador aleatorio

    public Escuela(int n) {
        this.n = n;
        this.asignaciones = new Asignacion[n + 1];  // índices 1 a n
        this.aulasAsignadas = new boolean[n + 1];
        this.profesAsignados = new boolean[n + 1];
        this.random = new Random();

        // Inicializar todo a false
        for (int i = 1; i <= n; i++) {
            aulasAsignadas[i] = false;
            profesAsignados[i] = false;
        }
    }

    public int getN() {
        return n;
    }

    public Asignacion[] getAsignaciones() {
        return asignaciones;
    }

    /**
     * Verifica si un aula está disponible
     */
    public boolean aulaDisponible(int numAula) {
        return !aulasAsignadas[numAula];
    }

    /**
     * Verifica si un profesor está disponible
     */
    public boolean profesorDisponible(int numProfesor) {
        return !profesAsignados[numProfesor];
    }

    /**
     * Verifica si un aula tiene capacidad para un curso
     * (Simulación aleatoria según enunciado)
     */
    public boolean aulaValida(int numAula, int numCurso) {
        return random.nextDouble() > 0.3;  // 70% probabilidad
    }

    /**
     * Verifica si un profesor tiene especialidad en un curso
     * (Simulación aleatoria según enunciado)
     */
    public boolean profesorEspecializado(int numProfesor, int numCurso) {
        return random.nextDouble() > 0.3;  // 70% probabilidad
    }

    /**
     * Asigna un aula y profesor a un curso
     */
    public void asignar(int numCurso, int numAula, int numProfesor) {
        asignaciones[numCurso] = new Asignacion(numAula, numCurso, numProfesor);
        aulasAsignadas[numAula] = true;
        profesAsignados[numProfesor] = true;
    }

    /**
     * Libera la asignación de un curso (para backtracking)
     */
    public void liberar(int numCurso) {
        if (asignaciones[numCurso] != null) {
            aulasAsignadas[asignaciones[numCurso].getAula()] = false;
            profesAsignados[asignaciones[numCurso].getProfesor()] = false;
            asignaciones[numCurso] = null;
        }
    }

    /**
     * Verifica si se han asignado todos los cursos
     */
    public boolean asignacionCompleta() {
        for (int i = 1; i <= n; i++) {
            if (asignaciones[i] == null) {
                return false;
            }
        }
        return true;
    }
}