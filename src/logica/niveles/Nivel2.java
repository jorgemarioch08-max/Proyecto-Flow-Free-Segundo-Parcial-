package logica.niveles;

import logica.enums.ColorPareja;
import logica.Nivel;
import logica.Tablero;

public class Nivel2 extends Nivel {

    public Nivel2() {
        super(2, 6, 150, 0);
    }

    @Override
    protected void ordenarPuntos(Tablero tablero) {
        tablero.addPareja(ColorPareja.AMARILLO, 0, 1, 4, 2);
        tablero.addPareja(ColorPareja.ROJO, 0, 5, 1, 1);
        tablero.addPareja(ColorPareja.AZUL, 1, 3, 5, 4);
        tablero.addPareja(ColorPareja.CIAN, 2, 1, 3, 2);
        tablero.addPareja(ColorPareja.VERDE, 2, 3, 4, 0);
        tablero.addPareja(ColorPareja.NARANJA, 2, 4, 4, 4);
    }
}