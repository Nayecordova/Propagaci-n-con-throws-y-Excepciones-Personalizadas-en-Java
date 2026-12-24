public class ValidadorCodigo {

    public String validar(String codigo) {
      if (codigo == null || codigo.trim().isEmpty()) {
    throw new CodigoEstudianteInvalidoException(
    "Codigo de estudiante invalido",
    codigo
);

}

        return "Codigo valido: " + codigo.trim();
    }
}
