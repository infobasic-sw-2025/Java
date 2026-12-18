package it.sharedmobility.dominio.utente;

public final class CategoriaPatente {

    public static final String AM = "AM";
    public static final String A = "A";
    public static final String B = "B";
    public static final String C = "C";

    private CategoriaPatente() {
    }

    public static boolean isValida(String categoria) {
        return AM.equals(categoria) || A.equals(categoria) || B.equals(categoria) || C.equals(categoria);
    }
}
