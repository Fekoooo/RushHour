
package hu.egyetem.rushhour.service;

import hu.egyetem.rushhour.model.jarmu;
import hu.egyetem.rushhour.model.jarmutulajdonos;
import hu.egyetem.rushhour.model.jatekos;
import hu.egyetem.rushhour.model.jatektabla;

public class jatekvezerlo {

    private final jatektabla tabla;
    private final jatekos ember;
    private final jatekos gep;

    private final mozgaskezelo mozgaskezelo;
    private final gepilepeskezelo gepilepeskezelo;
    private final gyozelemellenorzo gyozelemellenorzo;

    private boolean emberikorkovetkezik;
    private boolean jatekvege;
    private jarmutulajdonos gyoztes;

    public jatekvezerlo(
            jatektabla tabla,
            jatekos ember,
            jatekos gep) {

        if (tabla == null || ember == null || gep == null) {
            throw new IllegalArgumentException(
                    "A jatek adatai nem lehetnek null ertekuek!");
        }

        this.tabla = tabla;
        this.ember = ember;
        this.gep = gep;

        this.mozgaskezelo = new mozgaskezelo();
        this.gepilepeskezelo = new gepilepeskezelo();
        this.gyozelemellenorzo = new gyozelemellenorzo();

        this.emberikorkovetkezik = true;
        this.jatekvege = false;
        this.gyoztes = jarmutulajdonos.SEMLEGES;
    }

    public void emberilepes(String azonosito, int lepesszam) {

        if (jatekvege) {
            throw new IllegalStateException(
                    "A jatek mar veget ert!");
        }

        if (!emberikorkovetkezik) {
            throw new IllegalStateException(
                    "Most a gep kovetkezik!");
        }

        jarmu jarmu = keresjarmu(azonosito);

        if (jarmu == null) {
            throw new IllegalArgumentException(
                    "Nem talalhato ilyen jarmu!");
        }

        mozgaskezelo.mozgat(tabla, azonosito, lepesszam);

        if (gyozelemellenorzo.ellenoriz(
                tabla, jarmutulajdonos.HUMAN)) {

            jatekvege = true;
            gyoztes = jarmutulajdonos.HUMAN;
            ember.novelgyozelmek();
            return;
        }

        emberikorkovetkezik = false;
    }

    public void gepilepes() {

        if (jatekvege) {
            throw new IllegalStateException(
                    "A jatek mar veget ert!");
        }

        if (emberikorkovetkezik) {
            throw new IllegalStateException(
                    "Most az emberi jatekos kovetkezik!");
        }

        gepilepeskezelo.vegrehajtlepest(tabla);

        if (gyozelemellenorzo.ellenoriz(
                tabla, jarmutulajdonos.GEPI)) {

            jatekvege = true;
            gyoztes = jarmutulajdonos.GEPI;
            gep.novelgyozelmek();
            return;
        }

        emberikorkovetkezik = true;
    }

    private jarmu keresjarmu(String azonosito) {

        for (jarmu jarmu : tabla.getjarmuvek()) {
            if (jarmu.getazonosito().equals(azonosito)) {
                return jarmu;
            }
        }

        return null;
    }

    public boolean isemberikorkovetkezik() {
        return emberikorkovetkezik;
    }

    public boolean isjatekvege() {
        return jatekvege;
    }

    public jarmutulajdonos getgyoztes() {
        return gyoztes;
    }

    public jatektabla gettabla() {
        return tabla;
    }

    public jatekos getember() {
        return ember;
    }

    public jatekos getgep() {
        return gep;
    }
}
