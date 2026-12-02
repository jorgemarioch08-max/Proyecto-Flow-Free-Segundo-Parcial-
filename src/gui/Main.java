package gui;

import logica.Nivel;
import logica.niveles.Nivel1;
import logica.Tablero;

import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {
        Nivel nivel = new Nivel1();
        Tablero tablero = nivel.crearTablero();

        JFrame ventana = new JFrame("Nivel " + nivel.getNum());
        ventana.setSize(560, 640);
        ventana.setResizable(false);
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