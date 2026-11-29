package flowfree;

public class Casilla {

    private int fila;
    private int columna;
    private Punto punto;
    private Camino camino;

    public Casilla(int fila, int columna, Camino camino) {
        this.fila = fila;
        this.columna = columna;
        this.punto = null;
        this.camino = null;
    }

    public boolean isVacia() {
        return camino == null;
    }

    public boolean tienePunto() {
        return punto != null;
    }

    public boolean esVecina(Casilla ady) {
        int distancia =Math.abs(fila-ady.fila) + Math.abs(columna-ady.columna);
        return distancia == 1;
    }

    //Getters
    public int getFila() {
        return fila;
    }
    public int getColumna() {
        return columna;
    }
    public Punto getPunto() {
        return punto;
    }
    public Camino getCamino() {
        return camino;
    }

    //Setters
    public void setPunto(Punto punto) {
        this.punto = punto;
    }
    public void setCamino(Camino camino) {
        this.camino = camino;
    }
}
