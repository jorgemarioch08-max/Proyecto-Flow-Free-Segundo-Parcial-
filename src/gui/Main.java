package gui;

public class Main {

    public static void main(String[] args) {
        Ventana ventana = new Ventana();
        ventana.irA(new PantallaLogin(ventana));
        ventana.setVisible(true);
    }

}