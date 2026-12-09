package com.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class App {

    public static void main(String[] args) {
        // Creiamo un oggetto Saluto
        Saluto saluto = new Saluto("Mario", "Ciao dal mondo Maven!");

        // Convertiamo l'oggetto in JSON con Gson
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String json = gson.toJson(saluto);

        System.out.println("Oggetto originale: " + saluto);
        System.out.println();
        System.out.println("Conversione in JSON:");
        System.out.println(json);

        // Riconvertiamo il JSON in un oggetto Java
        Saluto ricostruito = gson.fromJson(json, Saluto.class);
        System.out.println();
        System.out.println("Ricostruito da JSON: " + ricostruito);
    }
}
