package gui;

import datosAdmin.FileManager;
import datosAdmin.Preferencias;
import datosAdmin.Usuario;

import javax.swing.*;
import java.util.Stack;

public class Ventana extends JFrame {

    private Stack<Pantalla> pila;
    private FileManager fileManager;
    private Usuario usuario;
    private Preferencias preferencias;

    public Ventana() {
        super("Flow Free");
        this.pila = new Stack<>();
        this.fileManager = new FileManager();
        this.usuario = null;
        this.preferencias = null;

        setSize(760, 880);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    //Pila de navegacion
    public void irA(Pantalla pantalla) {
        if (!pila.isEmpty()) {
            pila.peek().ocultar();
        }
        pila.push(pantalla);
        mostrarActual();
    }

    public void regresar() {
        if (pila.size() > 1) {
            pila.pop().liberar();
            mostrarActual();
        }
    }

    public void reiniciarEn(Pantalla pantalla) {
        while (!pila.isEmpty()) {
            pila.pop().liberar();
        }
        irA(pantalla);
    }

    private void mostrarActual() {
        Pantalla actual = pila.peek();
        setContentPane(actual);
        actual.mostrar();
        revalidate();
        repaint();
    }

    //Sesion
    public void iniciarSesion(Usuario usuario) {
        this.usuario = usuario;
        this.preferencias = fileManager.cargarPreferencias(usuario.getName());
        Idioma.setEspanol(preferencias.isEspanol());
    }

    public void cerrarSesion() {
        this.usuario = null;
        this.preferencias = null;
    }

    //Getters
    public FileManager getFileManager() {
        return fileManager;
    }
    public Usuario getUsuario() {
        return usuario;
    }
    public Preferencias getPreferencias() {
        return preferencias;
    }
}