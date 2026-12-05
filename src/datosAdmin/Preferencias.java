package datosAdmin;

import java.io.Serializable;

public class Preferencias implements Serializable {

    private static final long serialVersionUID = 1L;

    private double volumenMusica;
    private double volumenEfectos;
    private boolean mute;
    private boolean musicaActiva;
    private int pistaMenu;
    private int pistaMapa;
    private boolean espanol;
    private int avatar;

    public Preferencias() {
        this.volumenMusica = 0.8;
        this.volumenEfectos = 0.8;
        this.mute = false;
        this.musicaActiva = true;
        this.pistaMenu = 0;
        this.pistaMapa = 1;
        this.espanol = true;
        this.avatar = 0;
    }

    //Getters
    public double getVolumenMusica() {
        return volumenMusica;
    }
    public double getVolumenEfectos() {
        return volumenEfectos;
    }
    public boolean isMute() {
        return mute;
    }
    public boolean isMusicaActiva() {
        return musicaActiva;
    }
    public int getPistaMenu() {
        return pistaMenu;
    }
    public int getPistaMapa() {
        return pistaMapa;
    }
    public boolean isEspanol() {
        return espanol;
    }
    public int getAvatar() {
        return avatar;
    }

    //Setters
    public void setVolumenMusica(double volumenMusica) {
        this.volumenMusica = volumenMusica;
    }
    public void setVolumenEfectos(double volumenEfectos) {
        this.volumenEfectos = volumenEfectos;
    }
    public void setMute(boolean mute) {
        this.mute = mute;
    }
    public void setMusicaActiva(boolean musicaActiva) {
        this.musicaActiva = musicaActiva;
    }
    public void setPistaMenu(int pistaMenu) {
        this.pistaMenu = pistaMenu;
    }
    public void setPistaMapa(int pistaMapa) {
        this.pistaMapa = pistaMapa;
    }
    public void setEspanol(boolean espanol) {
        this.espanol = espanol;
    }
    public void setAvatar(int avatar) {
        this.avatar = avatar;
    }
}