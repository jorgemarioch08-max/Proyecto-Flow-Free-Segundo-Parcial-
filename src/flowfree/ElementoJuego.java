package flowfree;

import java.awt.*;

public abstract class ElementoJuego {

    private Color color;

    public ElementoJuego(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    public abstract void dibujar(Graphics2D g, int tam);

}
