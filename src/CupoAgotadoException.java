public class CupoAgotadoException extends Exception {
    private final String curso;
    private final int cuposDisponibles;

    public CupoAgotadoException(String mensaje, String curso, int cuposDisponibles) {
        super(mensaje);
        this.curso = curso;
        this.cuposDisponibles = cuposDisponibles;
    }

    public String getCurso() {
        return curso;
    }

    public int getCuposDisponibles() {
        return cuposDisponibles;
    }

    public String getDetalle() {
        return "Curso: " + curso + " | Cupos disponibles: " + cuposDisponibles;
    }
}
