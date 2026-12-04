
package hu.egyetem.rushhour.service;

import hu.egyetem.rushhour.model.jarmu;
import hu.egyetem.rushhour.model.jarmuirany;
import hu.egyetem.rushhour.model.jarmutulajdonos;
import hu.egyetem.rushhour.model.jatektabla;
import hu.egyetem.rushhour.model.kijarat;

import java.util.ArrayList;
import java.util.List;

public class mozgaskezelo {

    public void mozgat(jatektabla tabla, String azonosito, int lepesszam) {

        if (tabla == null || azonosito == null || azonosito.isBlank()) {
            throw new IllegalArgumentException("Ervenytelen bemenet!");
        }

        if (lepesszam == 0) {
            throw new IllegalArgumentException("A lepes nem lehet nulla!");
        }

        jarmu mozgatottjarmu = keresjarmu(tabla, azonosito);

        if (mozgatottjarmu == null) {
            throw new IllegalArgumentException("Nem talalhato ilyen jarmu!");
        }

        if (kilephet(tabla, mozgatottjarmu, lepesszam)) {

            if (!szabadazut(tabla, mozgatottjarmu, lepesszam)) {
                throw new IllegalArgumentException("Az ut foglalt!");
            }

            tabla.eltavolitjarmu(mozgatottjarmu);
            return;
        }

        if (!ervenyeslepes(tabla, mozgatottjarmu, lepesszam)) {
            throw new IllegalArgumentException("Ervenytelen lepes!");
        }

        int ujSor = mozgatottjarmu.getsor();
        int ujOszlop = mozgatottjarmu.getoszlop();

        if (mozgatottjarmu.getirany() == jarmuirany.VIZSZINTES) {
            ujOszlop += lepesszam;
        } else {
            ujSor += lepesszam;
        }

        mozgatottjarmu.setpozicio(ujSor, ujOszlop);
    }

    public List<Integer> lehetsegeslepesek(jatektabla tabla, jarmu jarmu) {

        List<Integer> lepesek = new ArrayList<>();

        if (tabla == null || jarmu == null) {
            return lepesek;
        }

        for (int lepes = 1; lepes < 20; lepes++) {

            if (ervenyeslepes(tabla, jarmu, lepes)
                    || (kilephet(tabla, jarmu, lepes)
                    && szabadazut(tabla, jarmu, lepes))) {

                lepesek.add(lepes);
            }

            if (ervenyeslepes(tabla, jarmu, -lepes)
                    || (kilephet(tabla, jarmu, -lepes)
                    && szabadazut(tabla, jarmu, -lepes))) {

                lepesek.add(-lepes);
            }
        }

        return lepesek;
    }

    public boolean ervenyeslepes(
            jatektabla tabla,
            jarmu jarmu,
            int lepesszam) {

        if (tabla == null || jarmu == null || lepesszam == 0) {
            return false;
        }

        if (!tabla.getjarmuvek().contains(jarmu)) {
            return false;
        }

        int ujSor = jarmu.getsor();
        int ujOszlop = jarmu.getoszlop();

        if (jarmu.getirany() == jarmuirany.VIZSZINTES) {
            ujOszlop += lepesszam;
        } else {
            ujSor += lepesszam;
        }

        if (ujSor < 0 || ujOszlop < 0) {
            return false;
        }

        if (jarmu.getirany() == jarmuirany.VIZSZINTES) {

            if (ujSor >= tabla.getsorok()
                    || ujOszlop + jarmu.gethossz() > tabla.getoszlopok()) {
                return false;
            }

        } else {

            if (ujOszlop >= tabla.getoszlopok()
                    || ujSor + jarmu.gethossz() > tabla.getsorok()) {
                return false;
            }
        }

        return szabadazut(tabla, jarmu, lepesszam);
    }

    private boolean kilephet(
            jatektabla tabla,
            jarmu jarmu,
            int lepesszam) {

        if (!jarmu.isceljarmu() || lepesszam == 0) {
            return false;
        }

        if (jarmu.gettulajdonos() == jarmutulajdonos.SEMLEGES) {
            return false;
        }

        kijarat kijarat = jarmu.gettulajdonos()
                == jarmutulajdonos.HUMAN
                ? tabla.gethumankijarat()
                : tabla.getgepikijarat();

        if (kijarat == null
                || kijarat.gettulajdonos() != jarmu.gettulajdonos()
                || kijarat.getirany() != jarmu.getirany()) {
            return false;
        }

        if (Integer.signum(lepesszam) != kijarat.getkilepesirany()) {
            return false;
        }

        int ujSor = jarmu.getsor();
        int ujOszlop = jarmu.getoszlop();

        if (jarmu.getirany() == jarmuirany.VIZSZINTES) {

            if (ujSor != kijarat.getsor()) {
                return false;
            }

            ujOszlop += lepesszam;

            if (lepesszam > 0) {
                return kijarat.getoszlop() == tabla.getoszlopok() - 1
                        && ujOszlop >= tabla.getoszlopok();
            }

            return kijarat.getoszlop() == 0
                    && ujOszlop + jarmu.gethossz() <= 0;

        } else {

            if (ujOszlop != kijarat.getoszlop()) {
                return false;
            }

            ujSor += lepesszam;

            if (lepesszam > 0) {
                return kijarat.getsor() == tabla.getsorok() - 1
                        && ujSor >= tabla.getsorok();
            }

            return kijarat.getsor() == 0
                    && ujSor + jarmu.gethossz() <= 0;
        }
    }

    private boolean szabadazut(
            jatektabla tabla,
            jarmu mozgatottjarmu,
            int lepesszam) {

        int tavolsag = Math.abs(lepesszam);

        for (int lepes = 1; lepes <= tavolsag; lepes++) {

            int vizsgaltSor = mozgatottjarmu.getsor();
            int vizsgaltOszlop = mozgatottjarmu.getoszlop();

            if (mozgatottjarmu.getirany() == jarmuirany.VIZSZINTES) {

                vizsgaltOszlop += lepesszam > 0
                        ? mozgatottjarmu.gethossz() - 1 + lepes
                        : -lepes;

            } else {

                vizsgaltSor += lepesszam > 0
                        ? mozgatottjarmu.gethossz() - 1 + lepes
                        : -lepes;
            }

            if (vizsgaltSor < 0
                    || vizsgaltOszlop < 0
                    || vizsgaltSor >= tabla.getsorok()
                    || vizsgaltOszlop >= tabla.getoszlopok()) {
                continue;
            }

            for (jarmu masikjarmu : tabla.getjarmuvek()) {

                if (masikjarmu == mozgatottjarmu) {
                    continue;
                }

                for (int i = 0; i < masikjarmu.gethossz(); i++) {

                    int masikSor = masikjarmu.getsor();
                    int masikOszlop = masikjarmu.getoszlop();

                    if (masikjarmu.getirany() == jarmuirany.VIZSZINTES) {
                        masikOszlop += i;
                    } else {
                        masikSor += i;
                    }

                    if (vizsgaltSor == masikSor
                            && vizsgaltOszlop == masikOszlop) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    private jarmu keresjarmu(jatektabla tabla, String azonosito) {

        for (jarmu jarmu : tabla.getjarmuvek()) {

            if (jarmu.getazonosito().equals(azonosito)) {
                return jarmu;
            }
        }

        return null;
    }
}
