public class DatosEntrada {
    private int n;

    public DatosEntrada(int n) {
        this.n = n;
    }

    public int getN() {
        return n;
    }

    @Override
    public String toString() {
        return "DatosEntrada =" + n + " ";
    }
}