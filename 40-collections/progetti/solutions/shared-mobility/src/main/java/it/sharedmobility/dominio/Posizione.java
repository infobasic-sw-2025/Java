package it.sharedmobility.dominio;

public final class Posizione {

    private final double latitudine;
    private final double longitudine;

    public Posizione(double latitudine, double longitudine) {
        if (latitudine < -90 || latitudine > 90) {
            throw new IllegalArgumentException("Latitudine fuori intervallo: " + latitudine);
        }
        if (longitudine < -180 || longitudine > 180) {
            throw new IllegalArgumentException("Longitudine fuori intervallo: " + longitudine);
        }
        this.latitudine = latitudine;
        this.longitudine = longitudine;
    }

    public double getLatitudine() {
        return latitudine;
    }

    public double getLongitudine() {
        return longitudine;
    }

    @Override
    public boolean equals(Object altro) {
        if (this == altro) {
            return true;
        }
        if (!(altro instanceof Posizione posizione)) {
            return false;
        }
        return Double.compare(latitudine, posizione.latitudine) == 0
                && Double.compare(longitudine, posizione.longitudine) == 0;
    }

    @Override
    public int hashCode() {
        return 31 * Double.hashCode(latitudine) + Double.hashCode(longitudine);
    }

    @Override
    public String toString() {
        return "(" + latitudine + ", " + longitudine + ")";
    }
}
