package gui;

import logica.enums.JuegoState;
import logica.Evento;
import logica.FlowFree;
import logica.Nivel;
import logica.enums.TipoEvento;
import logica.niveles.Nivel1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class PruebaJuego {

    public static void main(String[] args) {
        Nivel nivel = new Nivel1();
        FlowFree juego = new FlowFree(nivel);

        JFrame ventana = new JFrame("Nivel " + nivel.getNum());
        ventana.setSize(600, 680);
        ventana.setResizable(false);
        ventana.setLocationRelativeTo(null);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        PanelTablero panel = new PanelTablero(juego);
        ventana.add(panel, BorderLayout.CENTER);
        juego.setAlCambiar(() -> panel.repaint());

        JButton deshacer = new JButton("Deshacer");
        deshacer.addActionListener(e -> juego.encolar(new Evento(TipoEvento.DESHACER)));

        JButton reiniciar = new JButton("Reiniciar");
        reiniciar.addActionListener(e -> {
            if (juego.getEstado() == JuegoState.PERDIDO) {
                juego.reintentar();
            } else {
                juego.encolar(new Evento(TipoEvento.REINICIAR));
            }
        });

        JButton pausa = new JButton("Pausa");
        pausa.addActionListener(e -> {
            if (juego.getEstado() == JuegoState.PAUSADO) {
                juego.reanudar();
                pausa.setText("Pausa");
            } else {
                juego.pausar();
                pausa.setText("Reanudar");
            }
            panel.repaint();
        });

        JPanel botones = new JPanel();
        botones.add(deshacer);
        botones.add(reiniciar);
        botones.add(pausa);
        ventana.add(botones, BorderLayout.SOUTH);

        ventana.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                juego.detener();
            }
        });

        juego.iniciar();
        ventana.setVisible(true);
    }

}