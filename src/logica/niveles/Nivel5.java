package logica.niveles;

import logica.enums.ColorPareja;
import logica.Nivel;
import logica.Tablero;

public class Nivel5 extends Nivel {

    public Nivel5() {
        super(5, 9, 60, 3);
    }

    @Override
    protected void ordenarPuntos(Tablero tablero) {
        tablero.addPareja(ColorPareja.VERDE, 0, 7, 4, 5);
        tablero.addPareja(ColorPareja.ROSA, 1, 3, 4, 1);
        tablero.addPareja(ColorPareja.MORADO, 1, 4, 1, 7);
        tablero.addPareja(ColorPareja.AZUL, 1, 6, 5, 7);
        tablero.addPareja(ColorPareja.HUESO, 2, 4, 6, 2);
        tablero.addPareja(ColorPareja.ROJO, 3, 3, 7, 6);
        tablero.addPareja(ColorPareja.AMARILLO, 3, 4, 4, 6);
        tablero.addPareja(ColorPareja.CIAN, 4, 7, 8, 8);
        tablero.addPareja(ColorPareja.NARANJA, 5, 1, 7, 5);
    }
}