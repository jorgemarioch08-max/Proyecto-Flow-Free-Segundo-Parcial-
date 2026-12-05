package datosAdmin;

import java.io.Serializable;

public class ListaHistorial implements Serializable {

    private static final long serialVersionUID = 1L;

    private Nodo primero;
    private Nodo ultimo;
    private int cantidad;

    public ListaHistorial() {
        this.primero = null;
        this.ultimo = null;
        this.cantidad = 0;
    }

    public void agregar(RegistroPartida registro) {
        Nodo nuevo = new Nodo(registro);
        if (primero == null) {
            primero = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
        cantidad++;
    }

    public RegistroPartida[] toArray() {
        RegistroPartida[] registros = new RegistroPartida[cantidad];
        Nodo actual = primero;
        int i = 0;
        while (actual != null) {
            registros[i] = actual.getDato();
            actual = actual.getSiguiente();
            i++;
        }
        return registros;
    }

    public boolean isEmpty() {
        return primero == null;
    }

    //Getters
    public Nodo getPrimero() {
        return primero;
    }
    public int getCantidad() {
        return cantidad;
    }
}