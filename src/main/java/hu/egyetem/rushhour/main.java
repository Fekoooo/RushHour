
package hu.egyetem.rushhour;

import hu.egyetem.rushhour.model.jarmu;
import hu.egyetem.rushhour.model.jarmuirany;
import hu.egyetem.rushhour.model.jarmutulajdonos;
import hu.egyetem.rushhour.model.jatekos;
import hu.egyetem.rushhour.model.jatektabla;
import hu.egyetem.rushhour.model.kijarat;
import hu.egyetem.rushhour.service.jatekvezerlo;
import hu.egyetem.rushhour.ui.jatek;

public class main {

    public static void main(String[] args) {

        // Jatektabla letrehozasa
        jatektabla tabla = new jatektabla(6, 12);

        // Kijaratok beallitasa
        tabla.beallitkijarat(new kijarat(
                2, 11,
                jarmuirany.VIZSZINTES,
                1,
                jarmutulajdonos.HUMAN
        ));

        tabla.beallitkijarat(new kijarat(
                4, 0,
                jarmuirany.VIZSZINTES,
                -1,
                jarmutulajdonos.GEPI
        ));

        // Emberi celjarmu
        tabla.hozzaadjarmu(new jarmu(
                "A", 2, 2, 1,
                jarmuirany.VIZSZINTES,
                jarmutulajdonos.HUMAN,
                true
        ));

        // Gepi celjarmu
        tabla.hozzaadjarmu(new jarmu(
                "B", 2, 4, 9,
                jarmuirany.VIZSZINTES,
                jarmutulajdonos.GEPI,
                true
        ));

        // A emberi celjarmu utjat akadalyozo jarmuvek
        tabla.hozzaadjarmu(new jarmu(
                "C", 2, 1, 4,
                jarmuirany.FUGGOLEGES,
                jarmutulajdonos.SEMLEGES,
                false
        ));

        tabla.hozzaadjarmu(new jarmu(
                "D", 2, 1, 7,
                jarmuirany.FUGGOLEGES,
                jarmutulajdonos.SEMLEGES,
                false
        ));

        // A gepi celjarmu utjat akadalyozo jarmuvek
        tabla.hozzaadjarmu(new jarmu(
                "E", 2, 3, 2,
                jarmuirany.FUGGOLEGES,
                jarmutulajdonos.GEPI,
                false
        ));

        tabla.hozzaadjarmu(new jarmu(
                "F", 2, 3, 5,
                jarmuirany.FUGGOLEGES,
                jarmutulajdonos.SEMLEGES,
                false
        ));

        tabla.hozzaadjarmu(new jarmu(
                "G", 2, 3, 7,
                jarmuirany.FUGGOLEGES,
                jarmutulajdonos.GEPI,
                false
        ));

        // Jatekosok letrehozasa
        jatekos ember = new jatekos("Jatekos", false);
        jatekos gep = new jatekos("Gep", true);

        // Jatekvezerlo letrehozasa
        jatekvezerlo vezerlo = new jatekvezerlo(
                tabla,
                ember,
                gep
        );

        // Jatek inditasa
        jatek ujJatek = new jatek(vezerlo);
        ujJatek.start();
    }
}
