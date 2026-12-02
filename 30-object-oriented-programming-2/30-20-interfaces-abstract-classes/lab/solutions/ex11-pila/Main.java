public class Main {
    public static void main(String[] args) {
        // Programmare per interfacce: cambia solo il new, prova() resta uguale
        Pila p1 = new PilaFissa(3);
        Pila p2 = new PilaEstendibile(3);

        System.out.println("PilaFissa");
        prova(p1);
        System.out.println("PilaEstendibile");
        prova(p2);
    }

    public static void prova(Pila p) {
        String[] lettere = { "A", "B", "C", "D", "E" };
        for (String l : lettere) {
            if (!p.push(l)) {
                System.out.println("  " + l + " rifiutato: pila piena");
            }
        }
        System.out.println("  Elementi: " + p.dimensione());

        String estratti = "";
        while (!p.vuota()) {
            estratti += p.pop() + " ";
        }
        System.out.println("  Estratti: " + estratti.trim());
        System.out.println("  pop() su pila vuota: " + p.pop());
    }
}
