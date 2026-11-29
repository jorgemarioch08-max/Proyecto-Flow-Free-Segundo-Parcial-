package flowfree;

import java.awt.*;

public class Camino extends ElementoJuego{

    private Casilla[] casillas;
    private int longitud;
    private boolean conectado;

    public Camino(Color color, int capacidad) {
        super(color);
        this.casillas = new Casilla[capacidad];
        this.longitud = 0;
        this.conectado = false;
    }

    public void agregar(Casilla casilla){
        casillas[longitud] = casilla;
        longitud++;
        casilla.setCamino(this);
    }

    public int indiceDe(Casilla casilla){
        for (int i = 0; i < longitud; i++) {
            if (casillas[i] == casilla) {
                return i;
            }
        }
        return -1;
    }

    public void recortarDesde(int indice){
        for (int i = indice+1; i < longitud; i++) {
            casillas[i].setCamino(null);
            casillas[i] = null;
        }
        longitud = indice+1;
        conectado = false;
    }

    public void borrar() {
        for (int i = 0; i < longitud; i++) {
            casillas[i].setCamino(null);
            casillas[i] = null;
        }
        longitud = 0;
        conectado = false;
    }

    @Override
    public void dibujar(Graphics2D g, int tam) {
        if (longitud < 2) {
            return;
        }
        g.setColor(getColor());
        g.setStroke(new BasicStroke(tam*35/100f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        for (int i = 0; i < longitud-1; i++) {
            int x1 = casillas[i].getColumna()*tam + tam/2;
            int y1 = casillas[i].getFila()*tam + tam/2;
            int x2 = casillas[i+1].getColumna()*tam + tam/2;
            int y2 = casillas[i+1].getFila()*tam + tam/2;
            g.drawLine(x1, y1, x2, y2);
        }
    }

    //Getters
    public Casilla getCasilla(int indice) {
        return casillas[indice];
    }
    public Casilla getInicio() {
        return casillas[0];
    }
    public Casilla getUltima() {
        return casillas[longitud-1];
    }
    public int getLongitud() {
        return longitud;
    }
    public boolean isConectado() {
        return conectado;
    }

    //Setters
    public void setConectado(boolean conectado) {
        this.conectado = conectado;
    }
}
