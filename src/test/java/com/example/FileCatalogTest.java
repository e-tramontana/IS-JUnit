package com.example;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FileCatalogTest {
    private static final Catalogo catalog = new Catalogo();

    @BeforeAll
    static void init() {
        catalog.svuota();
        catalog.leggiFile("./", "Importi.csv");
    }

    @Test
    void dimensione() {
        assertTrue(catalog.getDimensione() > 1);
        assertNotEquals(null, catalog.getElemento(0));
    }


    void accesso() {
        Prodotto elem = catalog.getElemento(0);
        assertEquals(14.28f, elem.prezzo());
    }

    @Test
    void massimo() {
        catalog.calcolaMassimo();
        assertEquals(68.84f, catalog.getMassimo());
    }

    @Test
    void fileNonEsistente() {
        Catalogo c = new Catalogo();
        c.leggiFile("./", "abcd");
        assertEquals(0, c.getDimensione());
        c.calcolaMassimo();
        assertEquals(0, c.getMassimo());
        assertEquals(null, c.getElemento(0));
    }
}
