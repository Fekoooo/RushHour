
package hu.egyetem.rushhour.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class kijarattest {

    @Test
    void ervenyesKijaratLetrehozasa() {
        kijarat k = new kijarat(
                2,
                5,
                jarmuirany.VIZSZINTES,
                1,
                jarmutulajdonos.HUMAN
        );

        assertEquals(2, k.getsor());
        assertEquals(5, k.getoszlop());
        assertEquals(jarmuirany.VIZSZINTES, k.getirany());
        assertEquals(1, k.getkilepesirany());
        assertEquals(jarmutulajdonos.HUMAN, k.gettulajdonos());
    }

    @Test
    void negativSorHibatDob() {
        assertThrows(IllegalArgumentException.class,
                () -> new kijarat(
                        -1, 5,
                        jarmuirany.VIZSZINTES,
                        1,
                        jarmutulajdonos.HUMAN
                ));
    }

    @Test
    void negativOszlopHibatDob() {
        assertThrows(IllegalArgumentException.class,
                () -> new kijarat(
                        2, -1,
                        jarmuirany.VIZSZINTES,
                        1,
                        jarmutulajdonos.HUMAN
                ));
    }

    @Test
    void nullIranyHibatDob() {
        assertThrows(IllegalArgumentException.class,
                () -> new kijarat(
                        2, 5,
                        null,
                        1,
                        jarmutulajdonos.HUMAN
                ));
    }

    @Test
    void nullTulajdonosHibatDob() {
        assertThrows(IllegalArgumentException.class,
                () -> new kijarat(
                        2, 5,
                        jarmuirany.VIZSZINTES,
                        1,
                        null
                ));
    }

    @Test
    void ervenytelenKilepesiranyNulla() {
        assertThrows(IllegalArgumentException.class,
                () -> new kijarat(
                        2, 5,
                        jarmuirany.VIZSZINTES,
                        0,
                        jarmutulajdonos.HUMAN
                ));
    }

    @Test
    void ervenytelenKilepesiranyKetto() {
        assertThrows(IllegalArgumentException.class,
                () -> new kijarat(
                        2, 5,
                        jarmuirany.VIZSZINTES,
                        2,
                        jarmutulajdonos.HUMAN
                ));
    }

    @Test
    void ervenyesKilepesiranyMinuszEgy() {
        kijarat k = new kijarat(
                2, 5,
                jarmuirany.VIZSZINTES,
                -1,
                jarmutulajdonos.HUMAN
        );

        assertEquals(-1, k.getkilepesirany());
    }

    @Test
    void ervenyesKilepesiranyEgy() {
        kijarat k = new kijarat(
                2, 5,
                jarmuirany.VIZSZINTES,
                1,
                jarmutulajdonos.HUMAN
        );

        assertEquals(1, k.getkilepesirany());
    }

    @Test
    void fuggolegesKijaratLetrehozasa() {
        kijarat k = new kijarat(
                4, 3,
                jarmuirany.FUGGOLEGES,
                -1,
                jarmutulajdonos.HUMAN
        );

        assertEquals(jarmuirany.FUGGOLEGES, k.getirany());
        assertEquals(4, k.getsor());
        assertEquals(3, k.getoszlop());
    }
}
