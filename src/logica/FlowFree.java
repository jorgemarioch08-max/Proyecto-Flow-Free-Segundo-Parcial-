package logica;

import logica.enums.JuegoState;

import java.awt.*;
import java.util.concurrent.ArrayBlockingQueue;

public class FlowFree extends Juego {

    private Nivel nivel;
    private Tablero tablero;
    private int vidas;
    private int tiempoRestante;
    private int puntaje;

    //Hilos
    private ArrayBlockingQueue<Evento> cola;
    private HiloLogica hiloLogica;
    private HiloTemporizador hiloTemporizador;
    private Runnable alCambiar;

    public FlowFree(Nivel nivel) {
        super();
        this.nivel = nivel;
        this.tablero = nivel.crearTablero();
        this.vidas = 3;
        this.tiempoRestante = nivel.getTimeLimit();
        this.puntaje = 0;
        this.cola = new ArrayBlockingQueue<>(100);
    }

    @Override
    public void iniciar() {
        hiloLogica = new HiloLogica(this);
        hiloTemporizador = new HiloTemporizador(this);
        hiloLogica.start();
        hiloTemporizador.start();
    }

    @Override
    public void detener() {
        if (hiloLogica != null) {
            hiloLogica.detener();
        }
        if (hiloTemporizador != null) {
            hiloTemporizador.detener();
        }
    }

    //Cola de eventos
    public void encolar(Evento evento) {
        cola.offer(evento);
    }

    public Evento tomarEvento() throws InterruptedException {
        return cola.take();
    }

    @Override
    public synchronized void actualizar(Evento evento) {
        if (estado != JuegoState.JUGANDO) {
            return;
        }

        switch (evento.getTipo()) {
            case PRESIONAR:
                tablero.presionar(evento.getFila(), evento.getColumna());
                break;
            case ARRASTRAR:
                tablero.arrastrar(evento.getFila(), evento.getColumna());
                break;
            case SOLTAR:
                tablero.soltar();
                break;
            case DESHACER:
                tablero.deshacer();
                break;
            case REINICIAR:
                restartNivel();
                break;
        }

        if (checkVictoria()) {
            estado = JuegoState.GANADO;
            puntaje = tiempoRestante*10;
        } else if (nivel.getMaxFallos() > 0 && tablero.getFallos() > nivel.getMaxFallos()) {
            perderVida();
        }
        notificar();
    }

    //Timer
    public synchronized void tick() {
        if (estado !=  JuegoState.JUGANDO || tablero.getMovimientos() == 0) {
            return;
        }
        tiempoRestante--;
        if (tiempoRestante <= 0) {
            perderVida();
        }
        notificar();
    }

    private void perderVida() {
        vidas--;
        if (vidas <= 0) {
            estado = JuegoState.PERDIDO;
        } else  {
            restartNivel();
        }
    }

    private void restartNivel() {
        tablero = nivel.crearTablero();
        tiempoRestante = nivel.getTimeLimit();
    }

    public synchronized void reintentar() {
        vidas = 3;
        puntaje = 0;
        restartNivel();
        estado = JuegoState.JUGANDO;
        notificar();
    }

    @Override
    public synchronized boolean checkVictoria() {
        return tablero.isCompleto();
    }

    @Override
    public synchronized void dibujar(Graphics2D g, int tam) {
        ElementoJuego[] elementos = tablero.getElementos();
        for (int i = 0; i < elementos.length; i++) {
            elementos[i].dibujar(g, tam);
        }
    }

    private void notificar() {
        if (alCambiar != null) {
            alCambiar.run();
        }
    }

    public void setAlCambiar(Runnable alCambiar) {
        this.alCambiar = alCambiar;
    }

    //Getters
    public Nivel getNivel() {
        return nivel;
    }
    public synchronized int getSize() {
        return tablero.getSize();
    }
    public synchronized int getVidas() {
        return vidas;
    }
    public synchronized int getTiempoRestante() {
        return tiempoRestante;
    }
    public synchronized int getPuntaje() {
        return puntaje;
    }
    public synchronized int getMovimientos() {
        return tablero.getMovimientos();
    }
    public synchronized int getFallos() {
        return tablero.getFallos();
    }
    public synchronized int getConectados() {
        return tablero.getConectados();
    }
    public synchronized int getContCaminos() {
        return tablero.getContCaminos();
    }
    public synchronized int getPorcentaje() {
        return tablero.getPorcentaje();
    }
}
