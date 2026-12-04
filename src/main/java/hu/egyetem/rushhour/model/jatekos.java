package hu.egyetem.rushhour.model;

public class jatekos {

    private final String nev;
    private final boolean gepi;
    private int gyozelmek;

    public jatekos(String nev, boolean gepi) {

        if (nev == null || nev.isBlank()) {
            throw new IllegalArgumentException("A jatekos neve nem lehet ures!");
        }

        this.nev = nev;
        this.gepi = gepi;
        this.gyozelmek = 0;
    }

    public String getnev() {
        return nev;
    }

    public boolean isgepi() {
        return gepi;
    }

    public int getgyozelmek() {
        return gyozelmek;
    }

    public void novelgyozelmek() {
        gyozelmek++;
    }
}