package gui;

import logica.Tablero;

import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {
        Tablero tablero = new Tablero(5);
        tablero.addPareja(Color.RED, 0, 0, 4, 1);
        tablero.addPareja(Color.GREEN, 0, 2, 3, 1);
        tablero.addPareja(Color.YELLOW, 0, 4, 3, 3);
        tablero.addPareja(Color.BLUE, 1, 2, 4, 2);
        tablero.addPareja(Color.ORANGE, 1, 4, 4, 3);

        JFrame ventana = new JFrame("Prueba Tablero");
        ventana.setSize(560, 640);
        ventana.setResizable(false );
        ventana.setLocationRelativeTo(null);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        PanelTablero panel = new PanelTablero(tablero);
        ventana.add(panel, BorderLayout.CENTER);

        JButton deshacer = new JButton("Deshacer");
        deshacer.addActionListener(e -> {
            tablero.deshacer();
            panel.repaint();
        });
        ventana.add(deshacer, BorderLayout.SOUTH);
        ventana.setVisible(true);
    }

}