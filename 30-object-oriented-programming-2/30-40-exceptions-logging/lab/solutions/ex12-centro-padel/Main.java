// Esercizio 12 · Il centro padel
import java.util.logging.Logger;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    // Esegue una richiesta come "prenota 1 18 Rossi" o "disdici 1 18"
    static void esegui(CentroPadel centro, String richiesta) throws CampoOccupatoException {
        String[] parti = richiesta.split(" ");
        if (parti[0].equals("prenota") && parti.length == 4) {
            centro.prenota(Integer.parseInt(parti[1]), Integer.parseInt(parti[2]), parti[3]);
        } else if (parti[0].equals("disdici") && parti.length == 3) {
            centro.disdici(Integer.parseInt(parti[1]), Integer.parseInt(parti[2]));
        } else {
            throw new IllegalArgumentException("Comando sconosciuto: " + richiesta);
        }
    }

    public static void main(String[] args) {
        CentroPadel centro = new CentroPadel(2);
        String[] richieste = {
            "prenota 1 18 Rossi",
            "prenota 2 18 Verdi",
            "prenota 1 18 Neri",
            "prenota 3 10 Gallo",
            "prenota 2 23 Neri",
            "prenota 1 19 Neri",
            "disdici 2 10",
            "prenota 2 diciotto Neri",
            "disdici 2 18",
            "prenota 2 10 Gallo",
            "sposta 1 18 1 20"
        };

        int riuscite = 0;
        for (int i = 0; i < richieste.length; i++) {
            try {
                esegui(centro, richieste[i]);
                riuscite++;
            } catch (CampoOccupatoException e) {
                logger.warning(e.getMessage());
            } catch (NumberFormatException e) {
                // prima di IllegalArgumentException: NumberFormatException è una sua sottoclasse
                logger.warning("Numero non valido in \"" + richieste[i] + "\": " + e.getMessage());
            } catch (IllegalArgumentException | IllegalStateException e) {
                logger.warning("Richiesta rifiutata: " + e.getMessage());
            }
        }

        System.out.println("Richieste: " + richieste.length + ", riuscite: " + riuscite
                + ", rifiutate: " + (richieste.length - riuscite));
        centro.stampaPrenotazioni();
    }
}
