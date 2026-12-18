package it.sharedmobility.dominio;

public final class Importo {

    private Importo() {
    }

    public static String formatta(int centesimi) {
        String segno = centesimi < 0 ? "-" : "";
        int valoreAssoluto = Math.abs(centesimi);
        return String.format("%s%d,%02d €", segno, valoreAssoluto / 100, valoreAssoluto % 100);
    }
}
