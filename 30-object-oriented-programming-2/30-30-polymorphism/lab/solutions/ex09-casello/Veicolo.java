// Esercizio 9 · Casello autostradale
// sealed: solo le classi in permits possono implementare Veicolo
public sealed interface Veicolo permits Auto, Moto, Camion, Furgone {
    String getTarga();
}
