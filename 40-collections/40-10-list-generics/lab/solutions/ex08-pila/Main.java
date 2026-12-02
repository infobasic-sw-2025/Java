// Esercizio 8 · Pila generica
public class Main {
    public static void main(String[] args) {
        Pila<String> azioni = new Pila<>();
        azioni.push("scrivi \"Ciao\"");
        azioni.push("grassetto");
        azioni.push("colore rosso");
        System.out.println(azioni + ", " + azioni.size() + " azioni");

        annulla(azioni);
        annulla(azioni);
        System.out.println(azioni);
        System.out.println("Prossima da annullare: " + azioni.cima());
        annulla(azioni);
        annulla(azioni);
        System.out.println("---");

        String[] espressioni = { "(a + b) * [c - d]", "{[()]}", "(a + b]", "((x)", "x)(" };
        for (String e : espressioni) {
            System.out.println(e + (bilanciata(e) ? " bilanciata" : " non bilanciata"));
        }
    }

    static void annulla(Pila<String> azioni) {
        if (azioni.isEmpty()) {
            System.out.println("Niente da annullare");
        } else {
            System.out.println("Annullo: " + azioni.pop());
        }
    }

    // Ogni parentesi aperta va in pila; ogni chiusa deve corrispondere alla cima
    static boolean bilanciata(String testo) {
        Pila<Character> aperte = new Pila<>();
        for (int i = 0; i < testo.length(); i++) {
            char c = testo.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                aperte.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (aperte.isEmpty()) {
                    return false;
                }
                char aperta = aperte.pop();
                if ((c == ')' && aperta != '(') || (c == ']' && aperta != '[') || (c == '}' && aperta != '{')) {
                    return false;
                }
            }
        }
        return aperte.isEmpty();
    }
}
