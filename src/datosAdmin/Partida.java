package datosAdmin;

import java.io.Serializable;

public class Partida implements Serializable {
    private static final long serialVersionUID = 1L;

    private int espacio;
    private long creacionDate;
    private int nivelAlcanzado;
    private int vidas;
    private long tiempoJ;
    private boolean[] desbloqueados;
    private boolean[] completados;
    private int[] listaPuntos;

    public Partida(int espacio) {
        this.espacio = espacio;
        this.creacionDate = System.currentTimeMillis();
        this.nivelAlcanzado = 1;
        this.vidas = 3;
        this.tiempoJ = 0;
        this.desbloqueados = new boolean[5];
        this.completados = new boolean[5];
        this.listaPuntos = new int[5];
        desbloqueados[0] = true;
    }

    public void completarNivel(int nivel, int puntos) {
        completados[nivel-1] = true;
        if (puntos > listaPuntos[nivel-1]) {
            listaPuntos[nivel-1] = puntos;
        }
        if (nivel < 5) {
            desbloqueados[nivel] = true;
            if (nivel+1 > nivelAlcanzado) {
                nivelAlcanzado = nivel+1;
            }
        }
    }

    public int getPuntos() {
        int total = 0;
        for (int i = 0; i < listaPuntos.length; i++) {
            total += listaPuntos[i];
        }
        return total;
    }

    public void sumarTiempo(long segs) {
        this.tiempoJ += segs;
    }

    //Getters
    public int getEspacio() {
        return espacio;
    }
    public long getCreacionDate() {
        return creacionDate;
    }
    public int getNivelAlcanzado() {
        return nivelAlcanzado;
    }
    public int getVidas() {
        return vidas;
    }
    public long getTiempoJ() {
        return tiempoJ;
    }
    public boolean isDesbloqueado(int nivel) {
        return desbloqueados[nivel-1];
    }
    public boolean isCompletado(int nivel) {
        return completados[nivel-1];
    }
    public int getPuntosNivel(int nivel) {
        return listaPuntos[nivel-1];
    }

    //Setters
    public void setVidas(int vidas) {
        this.vidas = vidas;
    }
}
