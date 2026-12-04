
package hu.egyetem.rushhour.ui;

import hu.egyetem.rushhour.model.jarmu;
import hu.egyetem.rushhour.model.jarmuirany;
import hu.egyetem.rushhour.model.jatektabla;

public class palyamegjelenito {

    public void megjelenit(jatektabla tabla) {

        if (tabla == null) {
            throw new IllegalArgumentException(
                    "A tabla nem lehet null!");
        }

        int sorok = tabla.getsorok();
        int oszlopok = tabla.getoszlopok();

        char[][] mezok = new char[sorok][oszlopok];

        for (int sor = 0; sor < sorok; sor++) {
            for (int oszlop = 0; oszlop < oszlopok; oszlop++) {
                mezok[sor][oszlop] = '.';
            }
        }

        for (jarmu jarmu : tabla.getjarmuvek()) {

            char jel = jarmu.getazonosito()
                    .charAt(0);

            for (int i = 0; i < jarmu.gethossz(); i++) {

                int sor = jarmu.getsor();
                int oszlop = jarmu.getoszlop();

                if (jarmu.getirany() == jarmuirany.VIZSZINTES) {
                    oszlop += i;
                } else {
                    sor += i;
                }

                mezok[sor][oszlop] = jel;
            }
        }

        System.out.println();
        System.out.println("===== RUSH HOUR =====");

        for (int sor = 0; sor < sorok; sor++) {

            System.out.print(sor + " | ");

            for (int oszlop = 0; oszlop < oszlopok; oszlop++) {
                System.out.print(mezok[sor][oszlop] + " ");
            }

            System.out.println();
        }

        System.out.print("    ");

        for (int oszlop = 0; oszlop < oszlopok; oszlop++) {
            System.out.print("--");
        }

        System.out.println();

        System.out.print("    ");

        for (int oszlop = 0; oszlop < oszlopok; oszlop++) {
            System.out.print(oszlop + " ");
        }

        System.out.println();
    }
}
