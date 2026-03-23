package com.example;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test di unità per la classe {@link Catalogo}.
 * Esempio di test che non dipende da file esterni, ma solo da metodi pubblici.
 * Serve come esempio di uso di JUnit (test di unità).
 * Provare a implementare altri test per accrescere la copertura del codice.
 */
class CatalogTest {
    private static final Catalogo catalog = new Catalogo();

    @BeforeAll
    static void init() {
        catalog.svuota();
        catalog.inserisci("album,12.00,Rick,2025-01-15");
        catalog.inserisci("libro,10.50,Rick,2025-01-15");
        catalog.inserisci("matite,2.00,Rick,2025-01-15");
        catalog.inserisci("zaino,21.50,Rick,2025-01-15");
    }

    @Test
    void somma() {
        catalog.calcolaSomma();
        assertEquals(46.00f, catalog.getSomma());
    }

    @Test
    void massimo() {
        catalog.calcolaMassimo();
        assertEquals(21.50f, catalog.getMassimo());
    }

    @Test
    void dimensione() {
        assertEquals(4, catalog.getDimensione());
    }

    @Test
    void accesso() {
        assertEquals(10.50f, catalog.getElemento(1).prezzo());
        assertEquals(null, catalog.getElemento(-1));
        assertEquals(null, catalog.getElemento(10));
    }
}
