package datosAdmin;

import java.io.Serializable;

public class Estadisticas implements Serializable {
    private static final long serialVersionUID = 1L;

    private int partidas;
    private int nivelesCompletados;
    private long tiempoTotal;
    private int puntosT;
    private ListaHistorial historial;

    public Estadisticas() {
        this.partidas = 0;
        this.nivelesCompletados = 0;
        this.tiempoTotal = 0;
        this.puntosT = 0;
        this.historial = new ListaHistorial();
    }

    public void addPartida() {
        partidas++;
    }

    public void registrarNivel(RegistroPartida registro) {
        historial.agregar(registro);
        tiempoTotal += registro.getTiempo();
        if (registro.isWin()) {
            nivelesCompletados++;
            puntosT += registro.getPuntos();
        }
    }

    public long getTiempoPromedio() {
        if (historial.isEmpty()) {
            return 0;
        }
        return tiempoTotal/historial.getCantidad();
    }

    //Getters
    public int getPartidas() {
        return partidas;
    }
    public int getNivelesCompletados() {
        return nivelesCompletados;
    }
    public long getTiempoTotal() {
        return tiempoTotal;
    }
    public int getPuntosT() {
        return puntosT;
    }
    public ListaHistorial getHistorial() {
        return historial;
    }
}
