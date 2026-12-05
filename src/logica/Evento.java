package logica;

import logica.enums.TipoEvento;

public class Evento {
    private TipoEvento tipo;
    private int fila;
    private int columna;

    public Evento(TipoEvento tipo, int fila, int columna) {
        this.tipo = tipo;
        this.fila = fila;
        this.columna = columna;
    }

    //Eventos sin posición (soltar, deshacer y reiniciar)
    public Evento(TipoEvento tipo) {
        this(tipo, -1, -1);
    }

    //Getters
    public TipoEvento getTipo() {
        return tipo;
    }
    public int getFila() {
        return fila;
    }
    public int getColumna() {
        return columna;
    }
}
