package logica;

public class HiloTemporizador extends Thread {

    private FlowFree juego;
    private volatile boolean activo;

    public HiloTemporizador(FlowFree juego) {
        this.juego = juego;
        this.activo = true;
    }

    @Override
    public void run() {
        while (activo) {
            try {
                Thread.sleep(1000);
                juego.tick();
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
