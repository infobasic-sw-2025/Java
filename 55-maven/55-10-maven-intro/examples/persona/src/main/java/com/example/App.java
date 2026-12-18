package com.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class App {

    public static void main(String[] args) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        Persona persona = new Persona("Mario", "Rossi", 30);
        System.out.println("Oggetto Java:");
        System.out.println(persona);

        System.out.println();
        System.out.println("In JSON:");
        System.out.println(gson.toJson(persona));

        String json = """
                {
                    "nome": "Luigi",
                    "cognome": "Verdi",
                    "eta": 25
                }
                """;
        Persona daJson = gson.fromJson(json, Persona.class);
        System.out.println();
        System.out.println("Da JSON a oggetto Java:");
        System.out.println(daJson);
    }
}
