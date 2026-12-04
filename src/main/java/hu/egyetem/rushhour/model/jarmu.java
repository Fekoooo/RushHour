
package hu.egyetem.rushhour.model;

public class jarmu {

    private final String azonosito;
    private final int hossz;
    private int sor;
    private int oszlop;
    private final jarmuirany irany;
    private final jarmutulajdonos tulajdonos;
    private final boolean celjarmu;

    public jarmu(
            String azonosito,
            int hossz,
            int sor,
            int oszlop,
            jarmuirany irany,
            jarmutulajdonos tulajdonos,
            boolean celjarmu) {

        if (azonosito == null || azonosito.isBlank()) {
            throw new IllegalArgumentException(
                    "Az azonosito nem lehet ures!");
        }

        if (hossz < 2 || hossz > 3) {
            throw new IllegalArgumentException(
                    "A jarmu hossza csak 2 vagy 3 lehet!");
        }

        if (sor < 0 || oszlop < 0) {
            throw new IllegalArgumentException(
                    "A pozicio nem lehet negativ!");
        }

        if (irany == null) {
            throw new IllegalArgumentException(
                    "Az irany nem lehet null!");
        }

        if (tulajdonos == null) {
            throw new IllegalArgumentException(
                    "A tulajdonos nem lehet null!");
        }

        this.azonosito = azonosito;
        this.hossz = hossz;
        this.sor = sor;
        this.oszlop = oszlop;
        this.irany = irany;
        this.tulajdonos = tulajdonos;
        this.celjarmu = celjarmu;
    }

    public String getazonosito() {
        return azonosito;
    }

    public int gethossz() {
        return hossz;
    }

    public int getsor() {
        return sor;
    }

    public int getoszlop() {
        return oszlop;
    }

    public jarmuirany getirany() {
        return irany;
    }

    public jarmutulajdonos gettulajdonos() {
        return tulajdonos;
    }

    public boolean isceljarmu() {
        return celjarmu;
    }

    public void setpozicio(int sor, int oszlop) {

        if (sor < 0 || oszlop < 0) {
            throw new IllegalArgumentException(
                    "A pozicio nem lehet negativ!");
        }

        this.sor = sor;
        this.oszlop = oszlop;
    }
}
