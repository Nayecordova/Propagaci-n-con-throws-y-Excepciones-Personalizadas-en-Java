public class RegistroInscripcion {

    public String inscribir(String estudiante, String curso, int cuposDisponibles)
            throws CupoAgotadoException {
        if (cuposDisponibles <= 0) {
            throw new CupoAgotadoException(
                "No hay cupos disponibles para el estudiante " + estudiante,
                curso,
                cuposDisponibles
            );
        }
        return "Inscripcion confirmada para " + estudiante + " en " + curso;
    }
}
