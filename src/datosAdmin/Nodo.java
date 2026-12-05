package datosAdmin;

import java.io.Serializable;

public class Nodo implements Serializable {

    private static final long serialVersionUID = 1L;

    private RegistroPartida dato;
    private Nodo siguiente;

    public Nodo(RegistroPartida dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    //Getters
    public RegistroPartida getDato() {
        return dato;
    }
    public Nodo getSiguiente() {
        return siguiente;
    }

    //Setters
    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
}