
package hu.egyetem.rushhour.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class jarmutest {

    // Érvényes jármű létrehozása
    @Test
    void ervenyesJarmuLetrehozasa() {
        jarmu auto = new jarmu(
                "A",
                2,
                1,
                1,
                jarmuirany.VIZSZINTES,
                jarmutulajdonos.HUMAN,
                false
        );

        assertEquals("A", auto.getazonosito());
        assertEquals(2, auto.gethossz());
        assertEquals(1, auto.getsor());
        assertEquals(1, auto.getoszlop());
        assertEquals(jarmuirany.VIZSZINTES, auto.getirany());
        assertEquals(jarmutulajdonos.HUMAN, auto.gettulajdonos());
        assertFalse(auto.isceljarmu());
    }

    // Üres azonosító ellenőrzése
    @Test
    void uresAzonositoHibatDob() {
        assertThrows(IllegalArgumentException.class, () ->
                new jarmu(
                        "",
                        2,
                        1,
                        1,
                        jarmuirany.VIZSZINTES,
                        jarmutulajdonos.HUMAN,
                        false
                )
        );
    }

    // Null azonosító ellenőrzése
    @Test
    void nullAzonositoHibatDob() {
        assertThrows(IllegalArgumentException.class, () ->
                new jarmu(
                        null,
                        2,
                        1,
                        1,
                        jarmuirany.VIZSZINTES,
                        jarmutulajdonos.HUMAN,
                        false
                )
        );
    }

    // Túl hosszú jármű ellenőrzése
    @Test
    void ervenytelenHosszHibatDob() {
        assertThrows(IllegalArgumentException.class, () ->
                new jarmu(
                        "A",
                        4,
                        1,
                        1,
                        jarmuirany.VIZSZINTES,
                        jarmutulajdonos.HUMAN,
                        false
                )
        );
    }

    // Túl rövid jármű ellenőrzése
    @Test
    void tulRovidJarmuHibatDob() {
        assertThrows(IllegalArgumentException.class, () ->
                new jarmu(
                        "A",
                        1,
                        1,
                        1,
                        jarmuirany.VIZSZINTES,
                        jarmutulajdonos.HUMAN,
                        false
                )
        );
    }

    // Negatív sor ellenőrzése
    @Test
    void negativPozicioHibatDob() {
        assertThrows(IllegalArgumentException.class, () ->
                new jarmu(
                        "A",
                        2,
                        -1,
                        1,
                        jarmuirany.VIZSZINTES,
                        jarmutulajdonos.HUMAN,
                        false
                )
        );
    }

    // Null irány ellenőrzése
    @Test
    void nullIranyHibatDob() {
        assertThrows(IllegalArgumentException.class, () ->
                new jarmu(
                        "A",
                        2,
                        1,
                        1,
                        null,
                        jarmutulajdonos.HUMAN,
                        false
                )
        );
    }

    // Null tulajdonos ellenőrzése
    @Test
    void nullTulajdonosHibatDob() {
        assertThrows(IllegalArgumentException.class, () ->
                new jarmu(
                        "A",
                        2,
                        1,
                        1,
                        jarmuirany.VIZSZINTES,
                        null,
                        false
                )
        );
    }

    // Negatív oszlop ellenőrzése pozíciómódosításkor
    @Test
    void negativOszlopHibatDob() {
        jarmu auto = new jarmu(
                "A",
                2,
                1,
                1,
                jarmuirany.VIZSZINTES,
                jarmutulajdonos.HUMAN,
                false
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> auto.setpozicio(2, -1)
        );
    }

    // Pozíció módosításának ellenőrzése
    @Test
    void pozicioModositasa() {
        jarmu auto = new jarmu(
                "A",
                2,
                1,
                1,
                jarmuirany.VIZSZINTES,
                jarmutulajdonos.HUMAN,
                false
        );

        auto.setpozicio(3, 4);

        assertEquals(3, auto.getsor());
        assertEquals(4, auto.getoszlop());
    }
}
