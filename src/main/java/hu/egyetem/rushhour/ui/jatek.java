
package hu.egyetem.rushhour.ui;

import hu.egyetem.rushhour.model.jarmutulajdonos;
import hu.egyetem.rushhour.service.jatekvezerlo;

public class jatek {

    private final jatekvezerlo jatekvezerlo;
    private final palyamegjelenito palyamegjelenito;
    private final konzolkezelo konzolkezelo;

    public jatek(jatekvezerlo jatekvezerlo) {
        this(jatekvezerlo, new konzolkezelo());
    }

    public jatek(
            jatekvezerlo jatekvezerlo,
            konzolkezelo konzolkezelo) {

        if (jatekvezerlo == null || konzolkezelo == null) {
            throw new IllegalArgumentException(
                    "A jatekvezerlo es a konzolkezelo nem lehet null!");
        }

        this.jatekvezerlo = jatekvezerlo;
        this.konzolkezelo = konzolkezelo;
        this.palyamegjelenito = new palyamegjelenito();
    }

    public boolean start() {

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

        return jatekmenukiirasa();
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

    private boolean jatekmenukiirasa() {

        konzolkezelo.uzenet("");
        konzolkezelo.uzenet("========================");
        konzolkezelo.uzenet("       JATEK VEGE");
        konzolkezelo.uzenet("========================");
        konzolkezelo.uzenet("");
        konzolkezelo.uzenet("1. Uj jatek");
        konzolkezelo.uzenet("2. Kilepes");

        return konzolkezelo.kerujjatekot();
    }
}
