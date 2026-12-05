package logica.niveles;

import logica.enums.ColorPareja;
import logica.Nivel;
import logica.Tablero;

public class Nivel4 extends Nivel {

    public Nivel4() {
        super(4, 8, 100, 4);
    }

    @Override
    protected void ordenarPuntos(Tablero tablero) {
        tablero.addPareja(ColorPareja.AZUL, 0, 0, 7, 6);
        tablero.addPareja(ColorPareja.ROSA, 2, 1, 5, 5);
        tablero.addPareja(ColorPareja.NARANJA, 3, 0, 4, 6);
        tablero.addPareja(ColorPareja.MORADO, 3, 1, 3, 4);
        tablero.addPareja(ColorPareja.CIAN, 4, 0, 5, 4);
        tablero.addPareja(ColorPareja.ROJO, 4, 4, 6, 1);
        tablero.addPareja(ColorPareja.AMARILLO, 5, 3, 6, 2);
        tablero.addPareja(ColorPareja.VERDE, 5, 6, 7, 4);
    }
}