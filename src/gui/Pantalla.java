package gui;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public abstract class Pantalla extends JPanel {

    //Paleta de colores
    public static final Color FONDO = new Color(0x1F2226);
    public static final Color PANEL = new Color(0x374348);
    public static final Color CAJA = new Color(0x2A2F35);
    public static final Color CREMA = new Color(0xF4F1E8);
    public static final Color GRIS = new Color(0x7E929A);
    public static final Color ROJO = new Color(0xD9433E);
    public static final Color ROJO_BORDE = new Color(0xF05A54);
    public static final Color AZUL = new Color(0x3D8BFF);
    public static final Color AZUL_BORDE = new Color(0x8AB8FF);
    public static final Color AMARILLO = new Color(0xF2B63F);
    public static final Color AMARILLO_BORDE = new Color(0xFBD78F);
    public static final Color VERDE = new Color(0x5DBB78);
    public static final Color VERDE_BORDE = new Color(0x93E3AA);

    protected Ventana ventana;

    public Pantalla(Ventana ventana) {
        this.ventana = ventana;
        setBackground(FONDO);
    }

    protected abstract void construir();

    public void mostrar() {
        removeAll();
        construir();
        revalidate();
        repaint();
        setVisible(true);
    }

    public void ocultar() {
        setVisible(false);
    }

    public void liberar() {
        removeAll();
    }

    //Estilos
    protected JButton crearBoton(String texto, Color color, Color borde, int txtSize, int sizeX, int sizeY) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.BOLD, txtSize));
        boton.setForeground(CREMA);
        boton.setBackground(color);
        boton.setOpaque(true);
        boton.setFocusPainted(false);
        boton.setBorder(new LineBorder(borde, 3, true));
        boton.setAlignmentX(Component.CENTER_ALIGNMENT);
        boton.setMaximumSize(new Dimension(sizeX, sizeY));
        boton.setPreferredSize(new Dimension(sizeX, sizeY));
        return boton;
    }

    protected JLabel crearTitulo(String texto, int txtSize) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Arial", Font.BOLD, txtSize));
        label.setForeground(CREMA);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }

    protected JLabel crearTexto(String texto, Color color, int txtSize) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Arial", Font.BOLD, txtSize));
        label.setForeground(color);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }

    protected JTextField crearCampo(int txtSize, int sizeX, int sizeY) {
        JTextField campo = new JTextField();
        estiloCampo(campo, txtSize, sizeX, sizeY);
        return campo;
    }

    protected JCheckBox crearCheck(String texto) {
        JCheckBox check = new JCheckBox(texto);
        check.setFont(new Font("Arial", Font.PLAIN, 14));
        check.setForeground(GRIS);
        check.setOpaque(false);
        check.setFocusPainted(false);
        check.setAlignmentX(Component.CENTER_ALIGNMENT);
        return check;
    }

    protected JPasswordField crearCampoPassword(int txtSize, int sizeX, int sizeY) {
        JPasswordField campo = new JPasswordField();
        estiloCampo(campo, txtSize, sizeX, sizeY);
        return campo;
    }

    private void estiloCampo(JTextField campo, int txtSize, int sizeX, int sizeY) {
        campo.setFont(new Font("Arial", Font.PLAIN, txtSize));
        campo.setForeground(CREMA);
        campo.setBackground(CAJA);
        campo.setCaretColor(CREMA);
        campo.setBorder(BorderFactory.createCompoundBorder(new LineBorder(GRIS, 2, true),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        campo.setAlignmentX(Component.CENTER_ALIGNMENT);
        campo.setPreferredSize(new Dimension(sizeX, sizeY));
        campo.setMaximumSize(new Dimension(sizeX, sizeY));
    }
}