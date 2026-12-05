package gui;

import datosAdmin.Usuario;
import excepciones.CamposVaciosException;
import excepciones.PasswordIncorrectaException;
import excepciones.UsuarioNoExisteException;

import javax.swing.*;

public class PantallaLogin extends Pantalla {

    public PantallaLogin(Ventana ventana) {
        super(ventana);
    }

    @Override
    protected void construir() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JButton idioma = crearBoton(Idioma.t("English", "Español"), PANEL, GRIS, 14, 110, 34);
        JLabel titulo = crearTitulo("Flow Free", 52);
        JLabel subtitulo = crearTexto(Idioma.t("Iniciar sesión", "Log in"), GRIS, 20);
        JLabel lblUsuario = crearTexto(Idioma.t("Usuario", "Username"), CREMA, 16);
        JTextField campoUsuario = crearCampo(18, 320, 42);
        JLabel lblPassword = crearTexto(Idioma.t("Contraseña", "Password"), CREMA, 16);
        JPasswordField campoPassword = crearCampoPassword(18, 320, 42);
        JCheckBox mostrar = crearCheck(Idioma.t("Mostrar contraseña", "Show password"));
        JLabel error = crearTexto(" ", ROJO, 15);
        JButton ingresar = crearBoton(Idioma.t("Ingresar", "Log in"), AZUL, AZUL_BORDE, 18, 280, 50);
        JButton crearCuenta = crearBoton(Idioma.t("Crear cuenta", "Create account"), VERDE, VERDE_BORDE, 18, 280, 50);
        JButton salir = crearBoton(Idioma.t("Salir", "Exit"), ROJO, ROJO_BORDE, 18, 280, 50);

        add(Box.createVerticalStrut(20));
        add(idioma);
        add(Box.createVerticalStrut(60));
        add(titulo);
        add(Box.createVerticalStrut(8));
        add(subtitulo);
        add(Box.createVerticalStrut(50));
        add(lblUsuario);
        add(Box.createVerticalStrut(6));
        add(campoUsuario);
        add(Box.createVerticalStrut(18));
        add(lblPassword);
        add(Box.createVerticalStrut(6));
        add(campoPassword);
        add(Box.createVerticalStrut(8));
        add(mostrar);
        add(Box.createVerticalStrut(12));
        add(error);
        add(Box.createVerticalStrut(16));
        add(ingresar);
        add(Box.createVerticalStrut(14));
        add(crearCuenta);
        add(Box.createVerticalStrut(14));
        add(salir);

        idioma.addActionListener(e -> {
            Idioma.setEspanol(!Idioma.isEspanol());
            mostrar();
        });

        mostrar.addActionListener(e -> {
            if (mostrar.isSelected()) {
                campoPassword.setEchoChar((char) 0);
            } else {
                campoPassword.setEchoChar('•');
            }
        });

        ingresar.addActionListener(e -> {
            String name = campoUsuario.getText().trim();
            String password = new String(campoPassword.getPassword());
            try {
                Usuario usuario = ventana.getFileManager().login(name, password);
                ventana.iniciarSesion(usuario);
                ventana.irA(new PantallaMenu(ventana));
            } catch (CamposVaciosException ex) {
                error.setText(Idioma.t("Ningún campo debe estar vacío", "No field can be empty"));
            } catch (UsuarioNoExisteException ex) {
                error.setText(Idioma.t("El usuario no existe", "User does not exist"));
            } catch (PasswordIncorrectaException ex) {
                error.setText(Idioma.t("Contraseña incorrecta", "Wrong password"));
            }
        });

        crearCuenta.addActionListener(e -> ventana.irA(new PantallaRegistro(ventana)));

        salir.addActionListener(e -> System.exit(0));
    }
}