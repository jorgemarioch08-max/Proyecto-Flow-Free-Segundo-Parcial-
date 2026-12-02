package flowfree;

public class TableroState {
    private Casilla[][] rutas;
    private int[] longitudes;
    private boolean[] conectados;

    public TableroState(Camino[] caminos, int cantidad) {
        rutas = new Casilla[cantidad][];
        longitudes = new int[cantidad];
        conectados = new boolean[cantidad];

        for (int i = 0; i < cantidad; i++) {
            longitudes[i] = caminos[i].getLongitud();
            conectados[i] = caminos[i].isConectado();
            rutas[i] = new Casilla[longitudes[i]];
            for (int j = 0; j < longitudes[i]; j++) {
                rutas[i][j] = caminos[i].getCasilla(j);
            }
        }
    }

    //Getters
    public Casilla getCasilla(int camino, int indice){
        return rutas[camino][indice];
    }
    public int getLongitud(int camino){
        return longitudes[camino];
    }
    public boolean isConectado(int camino){
        return conectados[camino];
    }
}
