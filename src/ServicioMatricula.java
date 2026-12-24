public class ServicioMatricula {
    private final RegistroInscripcion registro;

    public ServicioMatricula(RegistroInscripcion registro) {
        this.registro = registro;
    }

    public String procesarInscripcion(String estudiante, String curso, int cuposDisponibles)
            throws CupoAgotadoException {
        return "Servicio OK -> " + registro.inscribir(estudiante, curso, cuposDisponibles);
    }
}
