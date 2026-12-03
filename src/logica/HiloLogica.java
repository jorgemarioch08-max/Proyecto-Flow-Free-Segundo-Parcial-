package logica;

public class HiloLogica extends Thread {

    private FlowFree juego;
    private volatile boolean activo;

    public HiloLogica(FlowFree juego) {
        this.juego = juego;
        this.activo = true;
    }

    @Override
    public void run() {
        while (activo) {
            try {
                Evento evento = juego.tomarEvento();
                juego.actualizar(evento);
            } catch (InterruptedException e) {
                activo = false;
            }
        }
    }

    public void detener() {
        activo = false;
        interrupt();
    }
}
