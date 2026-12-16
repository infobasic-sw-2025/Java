package model;

/**
 * Classe base per gli utenti della piattaforma.
 * Ogni utente ha nome, cognome, email e indirizzo.
 */
public class User {
    private Long id;
    private String nome;
    private String cognome;
    private String email;
    private String indirizzo;

    public User() {}

    public User(Long id, String nome, String cognome, String email, String indirizzo) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.indirizzo = indirizzo;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getIndirizzo() {
        return indirizzo;
    }

    public void setIndirizzo(String indirizzo) {
        this.indirizzo = indirizzo;
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", nome='" + nome + "', cognome='" + cognome + "'}";
    }
}
