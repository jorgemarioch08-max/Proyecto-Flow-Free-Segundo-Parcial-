package excepciones;

public class PasswordNoCoincideException extends Exception {
    public PasswordNoCoincideException() {
        super("Las contraseñas no coinciden");
    }
}
