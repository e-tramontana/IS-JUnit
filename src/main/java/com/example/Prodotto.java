package com.example;

/**
 * Rappresenta un prodotto con nome, prezzo, acquirente e data.
 * Un record è una classe immutabile che fornisce automaticamente costruttore, getter, equals.
 * Serve come esempio di uso di JUnit (test di unità).
 */
public record Prodotto(String nome, float prezzo, String acquirente, String data) {
    
}
