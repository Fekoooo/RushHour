package hu.egyetem.rushhour.model;

public class kijarat {

    private final int sor;
    private final int oszlop;
    private final jarmuirany irany;
    private final int kilepesirany;
    private final jarmutulajdonos tulajdonos;

    public kijarat(
            int sor,
            int oszlop,
            jarmuirany irany,
            int kilepesirany,
            jarmutulajdonos tulajdonos) {

        if (sor < 0 || oszlop < 0) {
            throw new IllegalArgumentException(
                    "A kijarat pozicioja nem lehet negativ!");
        }

        if (irany == null || tulajdonos == null) {
            throw new IllegalArgumentException(
                    "Az irany es a tulajdonos nem lehet null!");
        }

        if (kilepesirany != -1 && kilepesirany != 1) {
            throw new IllegalArgumentException(
                    "A kilepesirany csak -1 vagy 1 lehet!");
        }

        this.sor = sor;
        this.oszlop = oszlop;
        this.irany = irany;
        this.kilepesirany = kilepesirany;
        this.tulajdonos = tulajdonos;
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

    public int getkilepesirany() {
        return kilepesirany;
    }

    public jarmutulajdonos gettulajdonos() {
        return tulajdonos;
    }
}