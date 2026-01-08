public class DatosEntrada {
    private int n;  // número de cursos/aulas/profesores

    public DatosEntrada(int n) {
        this.n = n;
    }

    public int getN() {
        return n;
    }

    @Override
    public String toString() {
        return "DatosEntrada{n=" + n + "}";
    }
}