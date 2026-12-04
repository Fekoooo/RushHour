
package hu.egyetem.rushhour;

import hu.egyetem.rushhour.model.jarmu;
import hu.egyetem.rushhour.model.jarmuirany;
import hu.egyetem.rushhour.model.jarmutulajdonos;
import hu.egyetem.rushhour.model.jatekos;
import hu.egyetem.rushhour.model.jatektabla;
import hu.egyetem.rushhour.model.kijarat;
import hu.egyetem.rushhour.service.jatekvezerlo;
import hu.egyetem.rushhour.ui.jatek;
import hu.egyetem.rushhour.ui.konzolkezelo;

public class main {

    public static void main(String[] args) {

        konzolkezelo konzol = new konzolkezelo();

        boolean ujJatek;

        do {

            jatektabla tabla = letrehoztabla();

            jatekos ember = new jatekos("Jatekos", false);
            jatekos gep = new jatekos("Gep", true);

            jatekvezerlo vezerlo = new jatekvezerlo(
                    tabla,
                    ember,
                    gep
            );

            jatek aktualisJatek = new jatek(
                    vezerlo,
                    konzol
            );

            ujJatek = aktualisJatek.start();

        } while (ujJatek);
    }

    private static jatektabla letrehoztabla() {

        jatektabla tabla = new jatektabla(6, 12);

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

        tabla.hozzaadjarmu(new jarmu(
                "A", 2, 2, 1,
                jarmuirany.VIZSZINTES,
                jarmutulajdonos.HUMAN,
                true
        ));

        tabla.hozzaadjarmu(new jarmu(
                "B", 2, 4, 9,
                jarmuirany.VIZSZINTES,
                jarmutulajdonos.GEPI,
                true
        ));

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

        return tabla;
    }
}
