package excepciones;

public class PasswordIncorrectaException extends Exception {
    public PasswordIncorrectaException() {
        super("Contraseña incorrecta");
    }
}
