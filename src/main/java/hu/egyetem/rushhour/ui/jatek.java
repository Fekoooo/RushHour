
package hu.egyetem.rushhour.ui;

import hu.egyetem.rushhour.model.jarmutulajdonos;
import hu.egyetem.rushhour.service.jatekvezerlo;

public class jatek {

    private final jatekvezerlo jatekvezerlo;
    private final palyamegjelenito palyamegjelenito;
    private final konzolkezelo konzolkezelo;

    public jatek(jatekvezerlo jatekvezerlo) {

        if (jatekvezerlo == null) {
            throw new IllegalArgumentException(
                    "A jatekvezerlo nem lehet null!");
        }

        this.jatekvezerlo = jatekvezerlo;
        this.palyamegjelenito = new palyamegjelenito();
        this.konzolkezelo = new konzolkezelo();
    }

    public void start() {

        konzolkezelo.uzenet("Udvozol a Rush Hour jatek!");

        while (!jatekvezerlo.isjatekvege()) {

            palyamegjelenito.megjelenit(
                    jatekvezerlo.gettabla());

            if (jatekvezerlo.isemberikorkovetkezik()) {
                emberikorkezelese();
            } else {
                gepikorkezelese();
            }
        }

        palyamegjelenito.megjelenit(
                jatekvezerlo.gettabla());

        eredmenykiirasa();
    }

    private void emberikorkezelese() {

        try {
            konzolkezelo.uzenet("Te kovetkezel!");

            String azonosito = konzolkezelo.kerazonosito();
            int lepesszam = konzolkezelo.kerlepesszam();

            jatekvezerlo.emberilepes(
                    azonosito,
                    lepesszam);

        } catch (IllegalArgumentException
                 | IllegalStateException e) {

            konzolkezelo.uzenet(
                    "Hibas lepes: " + e.getMessage());
        }
    }

    private void gepikorkezelese() {

        konzolkezelo.uzenet("A gep kovetkezik...");

        try {
            jatekvezerlo.gepilepes();

        } catch (IllegalStateException e) {

            konzolkezelo.uzenet(
                    "A gep nem tud lepni: " + e.getMessage());

            throw e;
        }
    }

    private void eredmenykiirasa() {

        if (jatekvezerlo.getgyoztes()
                == jarmutulajdonos.HUMAN) {

            konzolkezelo.uzenet("Gratulalok! Nyertel!");

        } else if (jatekvezerlo.getgyoztes()
                == jarmutulajdonos.GEPI) {

            konzolkezelo.uzenet("A gep nyert!");

        } else {
            konzolkezelo.uzenet("A jatek veget ert.");
        }
    }
}
