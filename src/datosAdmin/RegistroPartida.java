package datosAdmin;

import java.io.Serializable;

public class RegistroPartida implements Serializable {

    private static final long serialVersionUID = 1L;

    private long fecha;
    private int nivel;
    private int puntos;
    private int tiempo;
    private boolean win;

    public RegistroPartida(int nivel, int puntos, int tiempo, boolean win) {
        this.fecha = System.currentTimeMillis();
        this.nivel = nivel;
        this.puntos = puntos;
        this.tiempo = tiempo;
        this.win = win;
    }

    //Getters
    public long getFecha() {
        return fecha;
    }
    public int getNivel() {
        return nivel;
    }
    public int getPuntos() {
        return puntos;
    }
    public int getTiempo() {
        return tiempo;
    }
    public boolean isWin() {
        return win;
    }
}