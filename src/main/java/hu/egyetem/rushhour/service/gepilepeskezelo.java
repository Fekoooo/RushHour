
package hu.egyetem.rushhour.service;

import hu.egyetem.rushhour.model.jarmu;
import hu.egyetem.rushhour.model.jatektabla;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class gepilepeskezelo {

    private final mozgaskezelo mozgaskezelo;
    private final Random veletlen;

    public gepilepeskezelo() {
        this.mozgaskezelo = new mozgaskezelo();
        this.veletlen = new Random();
    }

    public void vegrehajtlepest(jatektabla tabla) {

        if (tabla == null) {
            throw new IllegalArgumentException(
                    "A tabla nem lehet null!");
        }

        List<jarmu> mozgathatojarmuvek = new ArrayList<>();

        for (jarmu jarmu : tabla.getjarmuvek()) {

            if (!mozgaskezelo.lehetsegeslepesek(tabla, jarmu).isEmpty()) {
                mozgathatojarmuvek.add(jarmu);
            }
        }

        if (mozgathatojarmuvek.isEmpty()) {
            throw new IllegalStateException(
                    "A gepi jatekos nem talal ervenyes lepest!");
        }

        int jarmuindex = veletlen.nextInt(
                mozgathatojarmuvek.size());

        jarmu kivalasztottjarmu =
                mozgathatojarmuvek.get(jarmuindex);

        List<Integer> lepesek =
                mozgaskezelo.lehetsegeslepesek(
                        tabla,
                        kivalasztottjarmu);

        int lepesindex = veletlen.nextInt(lepesek.size());

        int kivalasztottlepes = lepesek.get(lepesindex);

        mozgaskezelo.mozgat(
                tabla,
                kivalasztottjarmu.getazonosito(),
                kivalasztottlepes);
    }
}
