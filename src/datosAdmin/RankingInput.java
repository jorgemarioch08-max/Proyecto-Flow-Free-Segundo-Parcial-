package datosAdmin;

public class RankingInput {
    private String name;
    private int puntos;

    public RankingInput(String name, int puntos) {
        this.name = name;
        this.puntos = puntos;
    }

    //Getters
    public String getName() {
        return name;
    }
    public int getPuntos() {
        return puntos;
    }
}
