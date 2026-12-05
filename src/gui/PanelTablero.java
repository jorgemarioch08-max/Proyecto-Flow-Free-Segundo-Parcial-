package gui;

import logica.enums.JuegoState;
import logica.Evento;
import logica.FlowFree;
import logica.enums.TipoEvento;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PanelTablero extends JPanel {

    private FlowFree juego;

    public PanelTablero(FlowFree juego) {
        this.juego = juego;
        setBackground(new Color(24, 26, 34));

        MouseAdapter mouse = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int tam = getTam();
                juego.encolar(new Evento(TipoEvento.PRESIONAR, Math.floorDiv(e.getY(), tam), Math.floorDiv(e.getX(), tam)));
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                int tam = getTam();
                juego.encolar(new Evento(TipoEvento.ARRASTRAR, Math.floorDiv(e.getY(), tam), Math.floorDiv(e.getX(), tam)));
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                juego.encolar(new Evento(TipoEvento.SOLTAR));
            }
        };
        addMouseListener(mouse);
        addMouseMotionListener(mouse);
    }

    private int getTam() {
        return (Math.min(getWidth(), getHeight()-60)-1) / juego.getSize();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 =  (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int n = juego.getSize();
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
        juego.dibujar(g2, tam);

        //Contadores temporales
        int t = juego.getTiempoRestante();
        String tiempo = t/60 + ":" + (t%60 < 10 ? "0" : "") + t%60;
        int max = juego.getNivel().getMaxFallos();
        String fallos = juego.getFallos() + (max > 0 ? "/" + max : "");

        g2.setColor(new Color(240, 240, 240));
        g2.setFont(new Font("Arial", Font.BOLD, 15));
        g2.drawString("Vidas: " + juego.getVidas() + "   Tiempo: " + tiempo + "   Mov: " + juego.getMovimientos()
                + "   Fallos: " + fallos + "   Parejas: " + juego.getConectados() + "/" + juego.getContCaminos()
                + "   " + juego.getPorcentaje() + "%", 10, n*tam + 24);

        JuegoState estado = juego.getEstado();
        if (estado == JuegoState.GANADO) {
            g2.drawString("Nivel completado! Puntaje: " + juego.getPuntaje(), 10, n*tam + 48);
        } else if (estado == JuegoState.PERDIDO) {
            g2.drawString("Sin vidas. Nivel perdido.", 10, n*tam + 48);
        } else if (estado == JuegoState.PAUSADO) {
            g2.drawString("PAUSA", 10, n*tam + 48);
        } else if (juego.getConectados() == juego.getContCaminos()) {
            g2.drawString("Todas las parejas conectadas, pero faltan casillas por llenar", 10, n*tam + 48);
        }
    }
}