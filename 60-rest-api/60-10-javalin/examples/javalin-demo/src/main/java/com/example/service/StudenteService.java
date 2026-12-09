package com.example.service;

import com.example.model.Studente;

import java.util.ArrayList;
import java.util.List;

// Classe di Business: dove ho la logica del mio applicativo
public class StudenteService {

    private final List<Studente> studenti = new ArrayList<>();
    private int prossimoId = 1; // mi serve nella POST quando vado a creare

    public StudenteService() {
        aggiungi(new Studente(0, "Anna", "Rossi"));
        aggiungi(new Studente(0, "Marco", "Bianchi"));
    }

    public List<Studente> trovaTutti() {
        return studenti;
    }

    // null se non c'è
    public Studente trovaPerId(int id) {
        for (Studente s : studenti) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public Studente aggiungi(Studente studente) {
        if (studente.getNome() == null || studente.getNome().isBlank()) {
            throw new IllegalArgumentException("Il nome è obbligatorio");
        }
        if (studente.getCognome() == null || studente.getCognome().isBlank()) {
            throw new IllegalArgumentException("Il cognome è obbligatorio");
        }
        studente.setId(prossimoId);
        prossimoId++;
        studenti.add(studente);
        return studente;
    }

    // true se l'ha tolto
    public boolean elimina(int id) {
        Studente s = trovaPerId(id);
        if (s == null) {
            return false;
        }
        studenti.remove(s);
        return true;
    }
}
