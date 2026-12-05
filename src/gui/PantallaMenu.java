package gui;

import datosAdmin.Usuario;

import javax.swing.*;
import java.awt.*;

public class PantallaMenu extends Pantalla {

    public PantallaMenu(Ventana ventana) {
        super(ventana);
    }

    @Override
    protected void construir() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        Usuario usuario = ventana.getUsuario();

        JLabel avatar = crearAvatar(usuario.getName(), 110);
        JLabel nombre = crearTexto(usuario.getName(), CREMA, 30);
        JLabel nombreCompleto = crearTexto(usuario.getFullName(), GRIS, 18);
        JButton jugar = crearBoton(Idioma.t("Jugar", "Play"), AZUL, AZUL_BORDE, 20, 300, 56);
        JButton configuracion = crearBoton(Idioma.t("Configuración", "Settings"), AMARILLO, AMARILLO_BORDE, 20, 300, 56);
        JButton estadisticas = crearBoton(Idioma.t("Estadísticas y ranking", "Stats and ranking"), VERDE, VERDE_BORDE, 20, 300, 56);
        JButton cerrarSesion = crearBoton(Idioma.t("Cerrar sesión", "Log out"), PANEL, GRIS, 20, 300, 56);
        JButton salir = crearBoton(Idioma.t("Salir", "Exit"), ROJO, ROJO_BORDE, 20, 300, 56);

        add(Box.createVerticalStrut(70));
        add(avatar);
        add(Box.createVerticalStrut(16));
        add(nombre);
        add(Box.createVerticalStrut(4));
        add(nombreCompleto);
        add(Box.createVerticalStrut(60));
        add(jugar);
        add(Box.createVerticalStrut(16));
        add(configuracion);
        add(Box.createVerticalStrut(16));
        add(estadisticas);
        add(Box.createVerticalStrut(16));
        add(cerrarSesion);
        add(Box.createVerticalStrut(16));
        add(salir);

        jugar.addActionListener(e -> proximamente());
        configuracion.addActionListener(e -> proximamente());
        estadisticas.addActionListener(e -> proximamente());

        cerrarSesion.addActionListener(e -> {
            ventana.cerrarSesion();
            ventana.reiniciarEn(new PantallaLogin(ventana));
        });

        salir.addActionListener(e -> System.exit(0));
    }

    //Temporal hasta tener las imagenes de los avatares
    private JLabel crearAvatar(String name, int tam) {
        JLabel avatar = new JLabel(name.substring(0, 1).toUpperCase(), SwingConstants.CENTER);
        avatar.setFont(new Font("Arial", Font.BOLD, tam/2));
        avatar.setForeground(CREMA);
        avatar.setBackground(AZUL);
        avatar.setOpaque(true);
        avatar.setAlignmentX(Component.CENTER_ALIGNMENT);
        avatar.setMaximumSize(new Dimension(tam, tam));
        avatar.setPreferredSize(new Dimension(tam, tam));
        return avatar;
    }

    //Temporal: estas opciones se conectan en los siguientes dias
    private void proximamente() {
        JOptionPane.showMessageDialog(this, Idioma.t("Disponible próximamente", "Coming soon"));
    }
}