package logica;

public abstract class Nivel {

    private int num;
    private int size;
    private int timeLimit;
    private int maxFallos;

    public Nivel(int num, int size, int timeLimit, int maxFallos) {
        this.num = num;
        this.size = size;
        this.timeLimit = timeLimit;
        this.maxFallos = maxFallos;
    }

    public Tablero crearTablero() {
        Tablero tablero = new Tablero(size);
        ordenarPuntos(tablero);
        return tablero;
    }

    protected abstract void ordenarPuntos(Tablero tablero);

    //Getters
    public int getNum() {
        return num;
    }
    public int getSize() {
        return size;
    }
    public int getTimeLimit() {
        return timeLimit;
    }
    public int getMaxFallos() {
        return maxFallos;
    }
}
