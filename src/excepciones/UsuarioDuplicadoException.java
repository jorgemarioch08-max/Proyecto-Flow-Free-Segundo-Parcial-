package excepciones;

public class UsuarioDuplicadoException extends Exception {
    public UsuarioDuplicadoException() {
        super("El nombre de usuario ya existe");
    }
}
