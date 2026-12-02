package gui;

import logica.ElementoJuego;
import logica.Tablero;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PanelTablero extends JPanel {

    private Tablero tablero;

    public PanelTablero(Tablero tablero) {
        this.tablero = tablero;
        setBackground(new Color(24, 26, 34));

        MouseAdapter mouse = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int tam = getTam();
                tablero.presionar(Math.floorDiv(e.getY(), tam), Math.floorDiv(e.getX(), tam));
                repaint();
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                int tam = getTam();
                tablero.arrastrar(Math.floorDiv(e.getY(), tam), Math.floorDiv(e.getX(), tam));
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                tablero.soltar();
                repaint();
            }
        };
        addMouseListener(mouse);
        addMouseMotionListener(mouse);
    }

    private int getTam() {
        return (Math.min(getWidth(), getHeight()-60)-1) / tablero.getSize();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 =  (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int n = tablero.getSize();
        int tam = getTam();

        //Fondo
        g2.setColor(new Color(14, 14, 18));
        g2.fillRect(0, 0, tam*n, tam*n);

        //Cuadricula
        g2.setColor(new Color(60, 64, 80));
        g2.setStroke(new BasicStroke(1));
        for (int i = 0; i <= n; i++) {
            g2.drawLine(0, i*tam, n*tam, i*tam);
            g2.drawLine(i*tam, 0, i*tam, n*tam);
        }

        //Caminos y puntos
        ElementoJuego[] elementos = tablero.getElementos();
        for (int i = 0; i < elementos.length; i++) {
            elementos[i].dibujar(g2, tam);
        }

        //Contadores temporales
        g2.setColor(new Color(240, 240, 240));
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.drawString("Movimientos: " + tablero.getMovimientos() + "   Fallos: " + tablero.getFallos()
                + "   Parejas: " + tablero.getConectados() + "/" + tablero.getContCaminos()
                + "   Llenado: " + tablero.getPorcentaje() + "%", 10, n*tam + 24);
        if (tablero.isCompleto()) {
            g2.drawString("Nivel completado!", 10, n*tam + 48);
        } else if (tablero.getConectados() == tablero.getContCaminos()) {
            g2.drawString("Todas las parejas conectadas, pero faltan casillas por llenar", 10, n*tam + 48);
        }
    }
}