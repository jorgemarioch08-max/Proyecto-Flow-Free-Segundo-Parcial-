package excepciones;

public class CamposVaciosException extends Exception {
    public CamposVaciosException() {
        super("Ningún campo debe estar vacío");
    }
}
