import java.util.Random;

public class Escuela {
    private int n;
    private Asignacion[] asignaciones;  // Asignaciones totales
    private boolean[] aulasAsignadas;   // Aulas ocupadas
    private boolean[] profesAsignados;  // Profesores ocupados
    private Random random;

    public Escuela(int n) {
        this.n = n;
        this.asignaciones = new Asignacion[n + 1];  // índices 1 a n
        this.aulasAsignadas = new boolean[n + 1];
        this.profesAsignados = new boolean[n + 1];
        this.random = new Random();

        for (int i = 1; i <= n; i++) { // Inicializar todo a false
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

    public boolean aulaDisponible(int numAula) {
        return !aulasAsignadas[numAula];
    }

    public boolean profesorDisponible(int numProfesor) {
        return !profesAsignados[numProfesor];
    }

    public boolean aulaValida(int numAula, int numCurso) {
        return random.nextDouble() > 0.3;  // 70% probabilidad
    }

    public boolean profesorEspecializado(int numProfesor, int numCurso) {
        return random.nextDouble() > 0.3;  // 70% probabilidad
    }

    public void asignar(int numCurso, int numAula, int numProfesor) {
        asignaciones[numCurso] = new Asignacion(numAula, numCurso, numProfesor);
        aulasAsignadas[numAula] = true;
        profesAsignados[numProfesor] = true;
    }

    public void liberar(int numCurso) {
        if (asignaciones[numCurso] != null) {
            aulasAsignadas[asignaciones[numCurso].getAula()] = false;
            profesAsignados[asignaciones[numCurso].getProfesor()] = false;
            asignaciones[numCurso] = null;
        }
    }

//    public boolean asignacionCompleta() {
//        for (int i = 1; i <= n; i++) {
//            if (asignaciones[i] == null) {
//                return false;
//            }
//        }
//        return true;
//    }
}