package flowfree;

import java.awt.*;

public class Punto extends ElementoJuego {

    private int fila;
    private int columna;
    private boolean seleccionado;

    public Punto(Color color, int fila, int columna) {
        super(color);
        this.fila = fila;
        this.columna = columna;
        this.seleccionado = false;
    }

    @Override
    public void dibujar(Graphics2D g, int tam) {
        int diametro = tam*6/10;
        int x = columna*tam + (tam-diametro)/2;
        int y = fila*tam + (tam-diametro)/2;

        g.setColor(getColor());
        g.fillOval(x, y, diametro, diametro);

        if (seleccionado) {
            Color c = getColor();
            Color claro = new Color((c.getRed()+255)/2, (c.getGreen()+255)/2, (c.getBlue()+255)/2);
            int grosor = tam/12;
            g.setColor(claro);
            g.setStroke(new BasicStroke(grosor));
            g.drawOval(x-grosor/2, y-grosor/2, diametro+grosor, diametro+grosor);
        }
    }

    public boolean esPareja(Punto punto) {
        return punto != null && punto != this && getColor().equals(punto.getColor());
   }

    //Getters
    public int getFila() {
        return fila;
    }
    public int getColumna() {
        return columna;
    }
    public boolean isSeleccionado() {
        return seleccionado;
    }

    //Setters
    public void setSeleccionado(boolean seleccionado) {
        this.seleccionado = seleccionado;
    }
}
