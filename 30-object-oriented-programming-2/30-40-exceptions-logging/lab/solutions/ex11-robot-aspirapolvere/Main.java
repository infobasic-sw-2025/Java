// Esercizio 11 · Il robot aspirapolvere
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        Robot robot = new Robot(50);
        String[] programma = {"cucina 20", "bagno dieci", "ingresso 0", "salotto 25", "camera 15", "studio 10"};

        for (int i = 0; i < programma.length; i++) {
            String[] parti = programma[i].split(" ");
            try {
                int minuti = Integer.parseInt(parti[1]);
                robot.pulisci(parti[0], minuti);
            } catch (NumberFormatException e) {
                // prima di IllegalArgumentException: NumberFormatException è una sua sottoclasse
                logger.warning("Comando ignorato, minuti non numerici: " + programma[i]);
            } catch (IllegalArgumentException e) {
                logger.warning("Comando ignorato: " + e.getMessage());
            } catch (BatteriaScaricaException e) {
                logger.log(Level.SEVERE, "Programma interrotto", e);
                break;
            }
        }
        System.out.println("Batteria finale: " + robot.getBatteria() + "%");
    }
}
