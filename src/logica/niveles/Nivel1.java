package logica.niveles;

import logica.enums.ColorPareja;
import logica.Nivel;
import logica.Tablero;

public class Nivel1 extends Nivel {
    public Nivel1() {
        super(1, 5, 165, 0);
    }

    @Override
    protected void ordenarPuntos(Tablero tablero) {
        tablero.addPareja(ColorPareja.ROJO, 0, 3, 2, 0);
        tablero.addPareja(ColorPareja.VERDE, 0, 4, 1, 3);
        tablero.addPareja(ColorPareja.AZUL, 1, 2, 3, 1);
        tablero.addPareja(ColorPareja.NARANJA, 3, 0, 3, 4);
        tablero.addPareja(ColorPareja.AMARILLO, 3, 3, 4, 4);
    }

}
