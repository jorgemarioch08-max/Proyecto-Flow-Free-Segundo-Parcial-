package datosAdmin;

import excepciones.*;
import logica.Seguridad;
import java.io.*;

public class FileManager {

    private static final String ROOT = "datosAdmin/usuarios";

    public FileManager() {
        new File(ROOT).mkdirs();
    }

    //Rutas
    private File carpeta(String name) {
        return new File(ROOT, name);
    }

    private File archivo(String name, String fileName) {
        return new File(carpeta(name), fileName);
    }

    private File archivoPartida(String name, int espacio) {
        return new File(carpeta(name), "partidas/partida" + espacio + ".dat");
    }

    private boolean guardar(File archivo, Object objeto) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(archivo))) {
            out.writeObject(objeto);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    private Object cargar(File archivo) {
        if (!archivo.exists()) {
            return null;
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(archivo))) {
            return in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return null;
        }
    }

    public Usuario registrar(String name, String fullName, String password, String confirmacion)
            throws CamposVaciosException, InvalidUsernameException, UsuarioDuplicadoException,
            InvalidPasswordException, PasswordNoCoincideException {

        if (name.isEmpty() || fullName.isEmpty() || password.isEmpty() || confirmacion.isEmpty()) {
            throw new CamposVaciosException();
        }
        if (name.contains(" ")) {
            throw new InvalidUsernameException();
        }
        if (carpeta(name).exists()) {
            throw new UsuarioDuplicadoException();
        }
        if (!Seguridad.isValid(password)) {
            throw new InvalidPasswordException();
        }
        if (!password.equals(confirmacion)) {
            throw new PasswordNoCoincideException();
        }

        new File(carpeta(name), "partidas").mkdirs();
        Usuario usuario = new Usuario(name, fullName, Seguridad.hash(password));
        guardarUsuario(usuario);
        guardarPreferencias(name, new Preferencias());
        guardarEstadisticas(name, new Estadisticas());
        return usuario;
    }

    public Usuario login(String name, String password)
            throws CamposVaciosException, UsuarioNoExisteException, PasswordIncorrectaException {

        if (name.isEmpty() || password.isEmpty()) {
            throw new CamposVaciosException();
        }
        Usuario usuario = cargarUsuario(name);
        if (usuario == null) {
            throw new UsuarioNoExisteException();
        }
        if (!usuario.getPasswordHash().equals(Seguridad.hash(password))) {
            throw new PasswordIncorrectaException();
        }
        usuario.setUltimaSesion(System.currentTimeMillis());
        guardarUsuario(usuario);
        return usuario;
    }

    //Perfil
    public Usuario cargarUsuario(String name) {
        return (Usuario) cargar(archivo(name, "perfil.dat"));
    }

    public void guardarUsuario(Usuario usuario) {
        guardar(archivo(usuario.getName(), "perfil.dat"), usuario);
    }

    //Preferencias
    public Preferencias cargarPreferencias(String name) {
        Preferencias preferencias = (Preferencias) cargar(archivo(name, "preferencias.dat"));
        if (preferencias == null) {
            preferencias = new Preferencias();
            guardarPreferencias(name, preferencias);
        }
        return preferencias;
    }

    public void guardarPreferencias(String name, Preferencias preferencias) {
        guardar(archivo(name, "preferencias.dat"), preferencias);
    }

    //Estadisticas
    public Estadisticas cargarEstadisticas(String name) {
        Estadisticas estadisticas = (Estadisticas) cargar(archivo(name, "estadisticas.dat"));
        if (estadisticas == null) {
            estadisticas = new Estadisticas();
            guardarEstadisticas(name, estadisticas);
        }
        return estadisticas;
    }

    public void guardarEstadisticas(String name, Estadisticas estadisticas) {
        guardar(archivo(name, "estadisticas.dat"), estadisticas);
    }

    //Partidas
    public Partida crearPartida(String name) {
        for (int i = 1; i <= 3; i++) {
            if (cargarPartida(name, i) == null) {
                Partida partida = new Partida(i);
                guardarPartida(name, partida);
                Estadisticas estadisticas = cargarEstadisticas(name);
                estadisticas.addPartida();
                guardarEstadisticas(name, estadisticas);
                return partida;
            }
        }
        return null;
    }

    public Partida cargarPartida(String name, int espacio) {
        return (Partida) cargar(archivoPartida(name, espacio));
    }

    public void guardarPartida(String name, Partida partida) {
        new File(carpeta(name), "partidas").mkdirs();
        guardar(archivoPartida(name, partida.getEspacio()), partida);
    }

    public Partida[] listarPartidas(String name) {
        Partida[] partidas = new Partida[3];
        for (int i = 0; i < 3; i++) {
            partidas[i] = cargarPartida(name, i+1);
        }
        return partidas;
    }

    public boolean eliminarPartida(String name, int espacio) {
        return archivoPartida(name, espacio).delete();
    }

    //Cuenta
    public void eliminarCuenta(String name) {
        borrarCarpeta(carpeta(name));
    }

    //Recursiva: borrarCarpeta
    private void borrarCarpeta(File archivo) {
        File[] hijos = archivo.listFiles();
        if (hijos != null) {
            for (int i = 0; i < hijos.length; i++) {
                borrarCarpeta(hijos[i]);
            }
        }
        archivo.delete();
    }

    //Ranking
    public RankingInput[] ranking() {
        File[] carpetas = new File(ROOT).listFiles();
        if (carpetas == null) {
            return new RankingInput[0];
        }
        RankingInput[] entradas = new RankingInput[carpetas.length];
        int total = recorrerUsuarios(carpetas, 0, entradas, 0);

        for (int i = 0; i < total-1; i++) {
            for (int j = 0; j < total-1-i; j++) {
                if (entradas[j].getPuntos() < entradas[j+1].getPuntos()) {
                    RankingInput aux = entradas[j];
                    entradas[j] = entradas[j+1];
                    entradas[j+1] = aux;
                }
            }
        }

        int cantidad = Math.min(total, 10);
        RankingInput[] top = new RankingInput[cantidad];
        for (int i = 0; i < cantidad; i++) {
            top[i] = entradas[i];
        }
        return top;
    }

    //Recursiva: recorrerUsuarios
    private int recorrerUsuarios(File[] carpetas, int i, RankingInput[] entradas, int total) {
        if (i == carpetas.length) {
            return total;
        }
        if (carpetas[i].isDirectory()) {
            String name = carpetas[i].getName();
            if (cargarUsuario(name) != null) {
                entradas[total] = new RankingInput(name, cargarEstadisticas(name).getPuntosT());
                total++;
            }
        }
        return recorrerUsuarios(carpetas, i+1, entradas, total);
    }
}
