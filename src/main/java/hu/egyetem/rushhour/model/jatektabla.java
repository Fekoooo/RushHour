
package hu.egyetem.rushhour.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class jatektabla {

    private final int sorok;
    private final int oszlopok;
    private final List<jarmu> jarmuvek;

    private kijarat humankijarat;
    private kijarat gepikijarat;

    public jatektabla(int sorok, int oszlopok) {

        if (sorok <= 0 || oszlopok <= 0) {
            throw new IllegalArgumentException(
                    "A tabla merete nem lehet nulla vagy negativ!");
        }

        this.sorok = sorok;
        this.oszlopok = oszlopok;
        this.jarmuvek = new ArrayList<>();
    }

    public int getsorok() {
        return sorok;
    }

    public int getoszlopok() {
        return oszlopok;
    }

    public List<jarmu> getjarmuvek() {
        return Collections.unmodifiableList(jarmuvek);
    }

    public void hozzaadjarmu(jarmu jarmu) {

        if (jarmu == null) {
            throw new IllegalArgumentException(
                    "A jarmu nem lehet null!");
        }

        if (!palyaelhataronbelul(jarmu)) {
            throw new IllegalArgumentException(
                    "A jarmu kivul esik a tablan!");
        }

        for (jarmu masikjarmu : jarmuvek) {
            if (utkozik(jarmu, masikjarmu)) {
                throw new IllegalArgumentException(
                        "A jarmuvek nem fedhetik egymast!");
            }
        }

        jarmuvek.add(jarmu);
    }

    public void eltavolitjarmu(jarmu jarmu) {

        if (jarmu == null || !jarmuvek.contains(jarmu)) {
            throw new IllegalArgumentException(
                    "A jarmu nem talalhato a tablan!");
        }

        jarmuvek.remove(jarmu);
    }

    private boolean palyaelhataronbelul(jarmu jarmu) {

        if (jarmu.getsor() < 0 || jarmu.getoszlop() < 0) {
            return false;
        }

        if (jarmu.getirany() == jarmuirany.VIZSZINTES) {
            return jarmu.getsor() < sorok
                    && jarmu.getoszlop() + jarmu.gethossz() <= oszlopok;
        }

        return jarmu.getoszlop() < oszlopok
                && jarmu.getsor() + jarmu.gethossz() <= sorok;
    }

    private boolean utkozik(jarmu elso, jarmu masodik) {

        for (int i = 0; i < elso.gethossz(); i++) {

            int elsoSor = elso.getsor();
            int elsoOszlop = elso.getoszlop();

            if (elso.getirany() == jarmuirany.VIZSZINTES) {
                elsoOszlop += i;
            } else {
                elsoSor += i;
            }

            for (int j = 0; j < masodik.gethossz(); j++) {

                int masodikSor = masodik.getsor();
                int masodikOszlop = masodik.getoszlop();

                if (masodik.getirany() == jarmuirany.VIZSZINTES) {
                    masodikOszlop += j;
                } else {
                    masodikSor += j;
                }

                if (elsoSor == masodikSor
                        && elsoOszlop == masodikOszlop) {
                    return true;
                }
            }
        }

        return false;
    }

    public void beallitkijarat(kijarat kijarat) {

        if (kijarat == null) {
            throw new IllegalArgumentException(
                    "A kijarat nem lehet null!");
        }

        if (kijarat.gettulajdonos() == jarmutulajdonos.HUMAN) {

            if (humankijarat != null) {
                throw new IllegalStateException(
                        "Az emberi kijarat mar be van allitva!");
            }

            humankijarat = kijarat;

        } else if (kijarat.gettulajdonos() == jarmutulajdonos.GEPI) {

            if (gepikijarat != null) {
                throw new IllegalStateException(
                        "A gepi kijarat mar be van allitva!");
            }

            gepikijarat = kijarat;

        } else {
            throw new IllegalArgumentException(
                    "Semleges jarmuhoz nem tartozhat kijarat!");
        }
    }

    public kijarat gethumankijarat() {
        return humankijarat;
    }

    public kijarat getgepikijarat() {
        return gepikijarat;
    }
}
