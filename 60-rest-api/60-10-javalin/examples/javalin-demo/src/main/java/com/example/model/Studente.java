package com.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// @Data genera getter, setter, toString, equals e hashCode
// @NoArgsConstructor serve a Jackson per creare l'oggetto dal JSON
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Studente {

    // anche long andrebbe bene, dipende dal contesto
    private int id;
    private String nome;
    private String cognome;
}
