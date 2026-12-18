package it.sharedmobility.dominio.veicolo;

public interface Alimentato {

    String getTipoEnergia();

    int getLivelloEnergia();

    void rifornisci();
}
