package datosAdmin;

import java.io.Serializable;

public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private String fullName;
    private String passwordHash;
    private long registroDate;
    private long ultimaSesion;

    public Usuario(String name, String fullName, String passwordHash) {
        this.name = name;
        this.fullName = fullName;
        this.passwordHash = passwordHash;
        this.registroDate = System.currentTimeMillis();
        this.ultimaSesion = registroDate;
    }

    //Getters
    public String getName() {
        return name;
    }
    public String getFullName() {
        return fullName;
    }
    public String getPasswordHash() {
        return passwordHash;
    }
    public long getRegistroDate() {
        return registroDate;
    }
    public long getUltimaSesion() {
        return ultimaSesion;
    }

    //Setters
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }
    public void setUltimaSesion(long ultimaSesion) {
        this.ultimaSesion = ultimaSesion;
    }
}
