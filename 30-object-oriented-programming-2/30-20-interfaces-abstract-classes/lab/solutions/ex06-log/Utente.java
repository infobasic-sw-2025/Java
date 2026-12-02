public class Utente implements Loggabile {
    private String nome;
    private String email;

    public Utente(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    @Override
    public String getInfo() {
        return "Utente " + nome + " <" + email + ">";
    }
}
