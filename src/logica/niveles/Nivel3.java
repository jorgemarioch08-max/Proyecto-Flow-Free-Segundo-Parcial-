package logica.niveles;

import logica.enums.ColorPareja;
import logica.Nivel;
import logica.Tablero;

public class Nivel3 extends Nivel {

    public Nivel3() {
        super(3, 7, 120, 5);
    }

    @Override
    protected void ordenarPuntos(Tablero tablero) {
        tablero.addPareja(ColorPareja.ROJO, 0, 0, 1, 3);
        tablero.addPareja(ColorPareja.VERDE, 1, 2, 2, 0);
        tablero.addPareja(ColorPareja.AZUL, 1, 4, 3, 2);
        tablero.addPareja(ColorPareja.ROSA, 1, 5, 5, 0);
        tablero.addPareja(ColorPareja.CIAN, 4, 5, 5, 1);
        tablero.addPareja(ColorPareja.NARANJA, 4, 6, 6, 0);
        tablero.addPareja(ColorPareja.AMARILLO, 5, 2, 5, 5);
    }
}