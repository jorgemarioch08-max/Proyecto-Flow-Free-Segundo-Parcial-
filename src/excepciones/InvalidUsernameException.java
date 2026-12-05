package excepciones;

public class InvalidUsernameException extends Exception {
    public InvalidUsernameException() {
        super("El nombre de usuario no puede tener espacios");
    }
}
