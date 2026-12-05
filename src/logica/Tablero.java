package logica;

import logica.enums.ColorPareja;
import java.awt.*;
import java.util.Stack;

public class Tablero {

    private Casilla[][] casillas;
    private int size;
    private Punto[] puntos;
    private int contPuntos;
    private Camino[] caminos;
    private int contCaminos;

    //Camino
    private Camino actual;
    private boolean huboCambio;
    private int movimientos;
    private int fallos;

    //Deshacer
    private Stack<TableroState> hist;
    private TableroState backState;

    public Tablero(int size) {
        this.size = size;
        casillas = new Casilla[size][size];
        this.puntos = new Punto[size*2];
        this.contPuntos = 0;
        this.caminos = new Camino[size];
        this.contCaminos = 0;
        this.actual = null;
        this.movimientos = 0;
        this.fallos = 0;
        this.hist = new Stack<>();

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                casillas[i][j] = new Casilla(i, j);
            }
        }
    }

    public void addPareja(ColorPareja color, int fila1, int columna1, int fila2, int columna2){
        Punto p1 = new Punto(color.getColor(),  fila1, columna1);
        Punto p2 = new Punto(color.getColor(),  fila2, columna2);

        casillas[fila1][columna1].setPunto(p1);
        casillas[fila2][columna2].setPunto(p2);

        puntos[contPuntos] = p1;
        puntos[contPuntos+1] = p2;
        contPuntos += 2;

        caminos[contCaminos] = new Camino(color.getColor(), size*size);
        contCaminos++;
    }

    public Camino getCamino(Color color) {
        for (int i = 0; i < contCaminos; i++) {
            if (caminos[i].getColor().equals(color)) {
                return caminos[i];
            }
        }
        return null;
    }

    //Mouse
    public void presionar(int fila, int columna) {
        if (!dentro(fila, columna)) {
            return;
        }
        if (isCompleto()){
            return;
        }
        Casilla casilla = casillas[fila][columna];
        huboCambio = false;
        backState = new TableroState(caminos, contCaminos);

        if (casilla.tienePunto()) {
            Camino camino = getCamino(casilla.getPunto().getColor());
            if (camino.getLongitud() > 0) {
                camino.borrar();
                huboCambio = true;
            }
            camino.agregar(casilla);
            actual = camino;
        } else if (casilla.getCamino() != null && !casilla.getCamino().isConectado()
                && casilla.getCamino().getUltima() == casilla) {
            actual = casilla.getCamino();
        } else {
            return;
        }
        actual.getInicio().getPunto().setSeleccionado(true);
    }

    public void arrastrar(int fila, int columna) {
        if (actual == null || !dentro(fila, columna)) {
            return;
        }
        Casilla destino = casillas[fila][columna];

        while (actual != null && actual.getUltima() != destino) {
            Casilla ultima = actual.getUltima();
            int f = ultima.getFila();
            int c = ultima.getColumna();

            if (f < fila) {
                f++;
            } else if (f > fila) {
                f--;
            } else if (c < columna) {
                c++;
            } else {
                c--;
            }

            if (!avanzar(casillas[f][c])) {
                break;
            }
        }
    }

    private boolean avanzar(Casilla casilla) {
        int indice = actual.indiceDe(casilla);
        if (indice >= 0) {
            actual.recortarDesde(indice);
            huboCambio = true;
            return true;
        }

        if (casilla.tienePunto()) {
            Punto origen = actual.getInicio().getPunto();
            if (casilla.getPunto().esPareja(origen)) {
                actual.agregar(casilla);
                actual.setConectado(checkConnection(actual, 0));
                huboCambio = true;
                soltar();
            }
            return false;
        }

        if (casilla.getCamino() != null) {
            casilla.getCamino().borrar();
            fallos++;
        }

        actual.agregar(casilla);
        huboCambio = true;
        return true;
    }

    public void soltar() {
        if (actual == null) {
            return;
        }
        if (huboCambio) {
            movimientos++;
            hist.push(backState);
        }
        actual.getInicio().getPunto().setSeleccionado(false);
        if (actual.getLongitud() == 1) {
            actual.borrar();
        }
        actual = null;
    }

    public void deshacer() {
        if (actual != null || hist.isEmpty() || isCompleto()) {
            return;
        }
        TableroState aux = hist.pop();

        for (int i = 0; i < contCaminos; i++) {
            caminos[i].borrar();
        }
        for (int i = 0; i < contCaminos; i++) {
            for (int j = 0; j < aux.getLongitud(i); j++) {
                caminos[i].agregar(aux.getCasilla(i, j));
            }
            caminos[i].setConectado(aux.isConectado(i));
        }
        movimientos++;
    }

    //Recursiva: verificarConexion
    private boolean checkConnection(Camino camino, int i) {
        Casilla casilla = camino.getCasilla(i);
        if (i == camino.getLongitud()-1) {
            Punto origen = camino.getInicio().getPunto();
            return casilla.tienePunto() && casilla.getPunto().esPareja(origen);
        }
        if (!casilla.esVecina(camino.getCasilla(i+1))) {
            return false;
        }
        return checkConnection(camino, i+1);
    }

    public int getConectados() {
        int c = 0;
        for (int i = 0; i < contCaminos; i++) {
            if (caminos[i].isConectado()) {
                c++;
            }
        }
        return c;
    }

    public int getPorcentaje() {
        int filled = 0;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!casillas[i][j].isVacia() && casillas[i][j].getCamino().isConectado()) {
                    filled++;
                }
            }
        }
        return filled*100 / (size*size);
    }

    public boolean isCompleto() {
        return getConectados() == contCaminos && getPorcentaje() == 100;
    }

    private boolean dentro(int fila, int columna) {
        return fila >= 0 && fila < size && columna >= 0 && columna < size;
    }

    public ElementoJuego[] getElementos() {
        ElementoJuego[] elementos = new ElementoJuego[contCaminos+contPuntos];
        for (int i = 0; i < contCaminos; i++) {
            elementos[i] = caminos[i];
        }
        for (int i = 0; i < contPuntos; i++) {
            elementos[contCaminos+i] = puntos[i];
        }
        return elementos;
    }

    //Getters
    public Casilla getCasilla(int fila, int columna) {
        return casillas[fila][columna];
    }
    public int getSize() {
        return size;
    }
    public Punto[] getPuntos() {
        return puntos;
    }
    public int getContPuntos() {
        return contPuntos;
    }
    public int getMovimientos() {
        return movimientos;
    }
    public int getFallos() {
        return fallos;
    }
    public int getContCaminos() {
        return contCaminos;
    }
}