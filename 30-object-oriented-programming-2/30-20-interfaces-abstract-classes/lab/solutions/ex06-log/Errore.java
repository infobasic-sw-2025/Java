public class Errore implements Loggabile {
    private String messaggio;

    public Errore(String messaggio) {
        this.messaggio = messaggio;
    }

    @Override
    public String getInfo() {
        return "Errore: " + messaggio;
    }

    // Ridefinisce il metodo default per evidenziare gli errori
    @Override
    public void log() {
        System.out.println(PREFISSO + "!!! " + getInfo() + " !!!");
    }
}
