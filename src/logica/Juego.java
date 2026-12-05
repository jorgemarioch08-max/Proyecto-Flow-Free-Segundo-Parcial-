package logica;

import logica.enums.JuegoState;

import java.awt.*;

public abstract class Juego {

    protected JuegoState estado;

    public Juego() {
        this.estado = JuegoState.JUGANDO;
    }

    public abstract void iniciar();

    public abstract void actualizar(Evento evento);

    public abstract void dibujar(Graphics2D g, int tam);

    public abstract boolean checkVictoria();

    public abstract void detener();

    public synchronized void pausar() {
        if (estado == JuegoState.JUGANDO) {
            estado = JuegoState.PAUSADO;
        }
    }

    public synchronized void reanudar() {
        if (estado == JuegoState.PAUSADO) {
            estado = JuegoState.JUGANDO;
        }
    }

    public  synchronized JuegoState getEstado() {
        return estado;
    }
}
