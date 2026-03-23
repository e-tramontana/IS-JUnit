package com.example;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe che legge da file, rappresenta una lista di importi, e fornisce metodi
 * granulari per il calcolo del totale e del valore massimo.
 * Serve come esempio di uso di JUnit (test di unità).
 * 
 * @version 1.5
 */
public class Catalogo {
    private List<Prodotto> prodotti = new ArrayList<>();
    private float totale = 0;
    private float massimo = 0;

    /**
     * Legge linea per linea il file, e riempie una lista.
     * 
     * @param cartella nome cartella
     * @param nomeFile nome file
     */
    public void leggiFile(String cartella, String nomeFile) {
        try (BufferedReader f = new BufferedReader(new FileReader(new File(cartella, nomeFile)))) {
            String riga = "";
            while ((riga = f.readLine()) != null)
                inserisci(riga);
        } catch (IOException e) {
            System.err.println("Errore di I/O: " + e.getMessage());
        }
    }

    /** Inserisce in lista solo valori distinti. */
    public void inserisci(String riga) {
        String[] campi = riga.split(",");
        if (campi.length != 4) {
            System.err.println("Riga malformata: " + riga);
            return;
        }
        if ("valore".equals(campi[1].trim())) // Salta l'intestazione del file
            return;
        String nome = campi[0].trim();
        float prezzo = 0;
        try {
            prezzo = Float.parseFloat(campi[1].trim());
        } catch (NumberFormatException e) {
            System.err.println("Conversione del prezzo fallita: " + campi[1]);
            return;
        }
        String acquirente = campi[2].trim();
        String data = campi[3].trim();
        Prodotto prodotto = new Prodotto(nome, prezzo, acquirente, data);
        if (!prodotti.contains(prodotto))
            prodotti.add(prodotto);
    }

    /** Calcola la somma dei valori in lista e aggiorna un attributo. */
    public void calcolaSomma() {
        totale = 0;
        for (Prodotto p : prodotti)
            totale += p.prezzo();
    }

    /** Calcola il massimo fra i valori in lista e aggiorna un attributo. */
    public void calcolaMassimo() {
        if (prodotti.isEmpty())
            return;
        massimo = prodotti.get(0).prezzo();
        for (Prodotto p : prodotti)
            if (massimo < p.prezzo())
                massimo = p.prezzo();

    }

    /** Aggiorna tutti gli attributi ai valori iniziali. */
    public void svuota() {
        prodotti = new ArrayList<>();
        totale = 0;
        massimo = 0;
    }

    public float getMassimo() {
        return massimo;
    }

    public float getSomma() {
        return totale;
    }

    public int getDimensione() {
        return prodotti.size();
    }

    public Prodotto getElemento(int indice) {
        if (indice < 0 || indice >= prodotti.size())
            return null;
        return prodotti.get(indice);
    }
}