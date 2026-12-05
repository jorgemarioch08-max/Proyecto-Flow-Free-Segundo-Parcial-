package excepciones;

public class InvalidPasswordException extends Exception {
    public InvalidPasswordException() {
        super("La contraseña no cumple los requisitos");
    }
}
