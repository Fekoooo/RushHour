
package hu.egyetem.rushhour.service;

import hu.egyetem.rushhour.model.jarmu;
import hu.egyetem.rushhour.model.jarmuirany;
import hu.egyetem.rushhour.model.jarmutulajdonos;
import hu.egyetem.rushhour.model.jatektabla;
import hu.egyetem.rushhour.model.kijarat;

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

        List<jarmu> jarmuvek = tabla.getjarmuvek();

        if (jarmuvek.isEmpty()) {
            throw new IllegalStateException(
                    "Nincs mozgathato jarmu!");
        }

        kijarat kijarat = tabla.getgepikijarat();

        List<lepesjelolt> jeloltek = new ArrayList<>();

        for (jarmu jarmu : jarmuvek) {

            if (jarmu.gettulajdonos()
                    != jarmutulajdonos.GEPI) {
                continue;
            }

            List<Integer> lepesek =
                    mozgaskezelo.lehetsegeslepesek(tabla, jarmu);

            for (int lepes : lepesek) {

                int pont = 0;

                // A gep sajat celjarmuvenek kijuttatasa
                if (jarmu.isceljarmu()) {
                    if (kijarat != null
                            && jarmu.getirany() == kijarat.getirany()
                            && Integer.signum(lepes)
                            == kijarat.getkilepesirany()) {

                        pont += 100;

                        if (kilepeslehetseges(tabla, jarmu, lepes)) {
                            pont += 10000;
                        }
                    }
                }

                // A celjarmu kijarat fele mozgatasa
                if (jarmu.isceljarmu() && kijarat != null) {
                    if (kijarat.getkilepesirany() == 1) {
                        pont += lepes > 0 ? 30 : -10;
                    } else {
                        pont += lepes < 0 ? 30 : -10;
                    }
                }

                // Elonyben reszesitjuk a nagyobb, hasznos lepest
                pont += Math.abs(lepes);

                jeloltek.add(new lepesjelolt(
                        jarmu.getazonosito(),
                        lepes,
                        pont
                ));
            }
        }

        if (jeloltek.isEmpty()) {
            throw new IllegalStateException(
                    "A gepi jatekos nem talal ervenyes lepest!");
        }

        int legjobbpont = Integer.MIN_VALUE;

        for (lepesjelolt jelolt : jeloltek) {
            if (jelolt.pont > legjobbpont) {
                legjobbpont = jelolt.pont;
            }
        }

        List<lepesjelolt> legjobblepesek = new ArrayList<>();

        for (lepesjelolt jelolt : jeloltek) {
            if (jelolt.pont == legjobbpont) {
                legjobblepesek.add(jelolt);
            }
        }

        lepesjelolt kivalasztott =
                legjobblepesek.get(
                        veletlen.nextInt(legjobblepesek.size())
                );

        mozgaskezelo.mozgat(
                tabla,
                kivalasztott.azonosito,
                kivalasztott.lepes
        );
    }

    private boolean kilepeslehetseges(
            jatektabla tabla,
            jarmu jarmu,
            int lepes) {

        return jarmu.isceljarmu()
                && mozgaskezelo.lehetsegeslepesek(
                tabla, jarmu
        ).contains(lepes);
    }

    private static class lepesjelolt {

        private final String azonosito;
        private final int lepes;
        private final int pont;

        private lepesjelolt(
                String azonosito,
                int lepes,
                int pont) {

            this.azonosito = azonosito;
            this.lepes = lepes;
            this.pont = pont;
        }
    }
}
