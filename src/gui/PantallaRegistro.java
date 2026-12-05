package gui;

import excepciones.*;
import logica.Seguridad;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;

public class PantallaRegistro extends Pantalla {

    private JLabel reqLongitud;
    private JLabel reqMayuscula;
    private JLabel reqMinuscula;
    private JLabel reqNumero;
    private JLabel reqSimbolo;

    public PantallaRegistro(Ventana ventana) {
        super(ventana);
    }

    @Override
    protected void construir() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel titulo = crearTitulo(Idioma.t("Crear cuenta", "Create account"), 40);
        JLabel lblUsuario = crearTexto(Idioma.t("Usuario (sin espacios)", "Username (no spaces)"), CREMA, 15);
        JTextField campoUsuario = crearCampo(17, 320, 40);
        JLabel lblNombre = crearTexto(Idioma.t("Nombre completo", "Full name"), CREMA, 15);
        JTextField campoNombre = crearCampo(17, 320, 40);
        JLabel lblPassword = crearTexto(Idioma.t("Contraseña", "Password"), CREMA, 15);
        JPasswordField campoPassword = crearCampoPassword(17, 320, 40);
        JLabel lblConfirmar = crearTexto(Idioma.t("Confirmar contraseña", "Confirm password"), CREMA, 15);
        JPasswordField campoConfirmar = crearCampoPassword(17, 320, 40);
        JCheckBox mostrar = crearCheck(Idioma.t("Mostrar contraseña", "Show password"));

        reqLongitud = crearTexto(Idioma.t("• Mínimo 8 caracteres", "• At least 8 characters"), GRIS, 14);
        reqMayuscula = crearTexto(Idioma.t("• Una mayúscula", "• One uppercase letter"), GRIS, 14);
        reqMinuscula = crearTexto(Idioma.t("• Una minúscula", "• One lowercase letter"), GRIS, 14);
        reqNumero = crearTexto(Idioma.t("• Un número", "• One number"), GRIS, 14);
        reqSimbolo = crearTexto(Idioma.t("• Un símbolo", "• One symbol"), GRIS, 14);

        JLabel error = crearTexto(" ", ROJO, 15);
        JButton registrar = crearBoton(Idioma.t("Registrarse", "Sign up"), VERDE, VERDE_BORDE, 18, 280, 50);
        JButton volver = crearBoton(Idioma.t("Volver", "Back"), PANEL, GRIS, 18, 280, 50);

        add(Box.createVerticalStrut(40));
        add(titulo);
        add(Box.createVerticalStrut(30));
        add(lblUsuario);
        add(Box.createVerticalStrut(5));
        add(campoUsuario);
        add(Box.createVerticalStrut(12));
        add(lblNombre);
        add(Box.createVerticalStrut(5));
        add(campoNombre);
        add(Box.createVerticalStrut(12));
        add(lblPassword);
        add(Box.createVerticalStrut(5));
        add(campoPassword);
        add(Box.createVerticalStrut(12));
        add(lblConfirmar);
        add(Box.createVerticalStrut(5));
        add(campoConfirmar);
        add(Box.createVerticalStrut(6));
        add(mostrar);
        add(Box.createVerticalStrut(10));
        add(reqLongitud);
        add(reqMayuscula);
        add(reqMinuscula);
        add(reqNumero);
        add(reqSimbolo);
        add(Box.createVerticalStrut(10));
        add(error);
        add(Box.createVerticalStrut(12));
        add(registrar);
        add(Box.createVerticalStrut(12));
        add(volver);

        //Lista de verificacion en tiempo real
        campoPassword.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                actualizarRequisitos(new String(campoPassword.getPassword()));
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                actualizarRequisitos(new String(campoPassword.getPassword()));
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                actualizarRequisitos(new String(campoPassword.getPassword()));
            }
        });

        mostrar.addActionListener(e -> {
            char eco = mostrar.isSelected() ? (char) 0 : '•';
            campoPassword.setEchoChar(eco);
            campoConfirmar.setEchoChar(eco);
        });

        registrar.addActionListener(e -> {
            String name = campoUsuario.getText().trim();
            String fullName = campoNombre.getText().trim();
            String password = new String(campoPassword.getPassword());
            String confirmacion = new String(campoConfirmar.getPassword());
            try {
                ventana.getFileManager().registrar(name, fullName, password, confirmacion);
                JOptionPane.showMessageDialog(this, Idioma.t("Cuenta creada. Ya puedes iniciar sesión.",
                        "Account created. You can now log in."));
                ventana.regresar();
            } catch (CamposVaciosException ex) {
                error.setText(Idioma.t("Ningún campo debe estar vacío", "No field can be empty"));
            } catch (InvalidUsernameException ex) {
                error.setText(Idioma.t("El usuario no puede tener espacios", "Username cannot contain spaces"));
            } catch (UsuarioDuplicadoException ex) {
                error.setText(Idioma.t("Ese usuario ya existe", "That username already exists"));
            } catch (InvalidPasswordException ex) {
                error.setText(Idioma.t("La contraseña no cumple los requisitos", "Password does not meet the requirements"));
            } catch (PasswordNoCoincideException ex) {
                error.setText(Idioma.t("Las contraseñas no coinciden", "Passwords do not match"));
            }
        });

        volver.addActionListener(e -> ventana.regresar());
    }

    private void actualizarRequisitos(String password) {
        marcar(reqLongitud, Seguridad.hasLength(password));
        marcar(reqMayuscula, Seguridad.hasUpperCase(password));
        marcar(reqMinuscula, Seguridad.hasLowerCase(password));
        marcar(reqNumero, Seguridad.hasDigits(password));
        marcar(reqSimbolo, Seguridad.hasSpecialCharacters(password));
    }

    private void marcar(JLabel requisito, boolean cumple) {
        if (cumple) {
            requisito.setForeground(VERDE);
        } else {
            requisito.setForeground(GRIS);
        }
    }
}