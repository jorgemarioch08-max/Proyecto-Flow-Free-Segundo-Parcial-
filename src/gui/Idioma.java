package gui;

public class Idioma {

    private static boolean espanol = true;

    public static String t(String es, String en) {
        if (espanol) {
            return es;
        }
        return en;
    }

    public static boolean isEspanol() {
        return espanol;
    }

    public static void setEspanol(boolean espanol) {
        Idioma.espanol = espanol;
    }
}