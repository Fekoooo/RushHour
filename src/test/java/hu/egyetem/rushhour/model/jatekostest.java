
package hu.egyetem.rushhour.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class jatekostest {

    @Test
    void ervenyesJatekosLetrehozasa() {
        jatekos j = new jatekos("Mate", false);

        assertEquals("Mate", j.getnev());
        assertFalse(j.isgepi());
        assertEquals(0, j.getgyozelmek());
    }

    @Test
    void gepiJatekosLetrehozasa() {
        jatekos j = new jatekos("Gep", true);

        assertEquals("Gep", j.getnev());
        assertTrue(j.isgepi());
    }

    @Test
    void uresNevHibatDob() {
        assertThrows(IllegalArgumentException.class,
                () -> new jatekos("", false));
    }

    @Test
    void nullNevHibatDob() {
        assertThrows(IllegalArgumentException.class,
                () -> new jatekos(null, false));
    }

    @Test
    void csakSzokozNevHibatDob() {
        assertThrows(IllegalArgumentException.class,
                () -> new jatekos("   ", false));
    }

    @Test
    void gyozelmekNovelese() {
        jatekos j = new jatekos("Mate", false);

        j.novelgyozelmek();

        assertEquals(1, j.getgyozelmek());
    }

    @Test
    void tobbGyozelemNovelese() {
        jatekos j = new jatekos("Mate", false);

        j.novelgyozelmek();
        j.novelgyozelmek();
        j.novelgyozelmek();

        assertEquals(3, j.getgyozelmek());
    }
}
