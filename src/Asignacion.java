public class Asignacion {
    private int aula;
    private int curso;
    private int profesor;

    public Asignacion(int aula, int curso, int profesor) {
        this.aula = aula;
        this.curso = curso;
        this.profesor = profesor;
    }

    public int getAula() {
        return aula;
    }

//    public int getCurso() {
//        return curso;
//    }

    public int getProfesor() {
        return profesor;
    }

    @Override
    public String toString() {
        return aula + " " + curso + " " + profesor;
    }
}