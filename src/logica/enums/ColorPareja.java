package logica.enums;

import java.awt.*;

public enum ColorPareja {
    ROJO(0xD9433E),
    AZUL(0x3D8BFF),
    AMARILLO(0xF2B63F),
    VERDE(0x5DBB78),
    NARANJA(0xF07A2E),
    MORADO(0x9B6BD3),
    CIAN(0x3FC6D9),
    ROSA(0xE8578E),
    HUESO(0xF4F1E8);

    private final Color color;

    ColorPareja(int rgb) {
        this.color = new Color(rgb);
    }

    public Color getColor() {
        return color;
    }
}
