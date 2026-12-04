
package hu.egyetem.rushhour.ui;

import java.util.Scanner;

public class konzolkezelo {

    private final Scanner scanner;

    public konzolkezelo() {
        this.scanner = new Scanner(System.in);
    }

    public String kerazonosito() {

        System.out.print("Add meg a jarmu azonositóját: ");

        String azonosito = scanner.nextLine().trim();

        if (azonosito.isBlank()) {
            throw new IllegalArgumentException(
                    "A jarmu azonositója nem lehet ures!");
        }

        return azonosito;
    }

    public int kerlepesszam() {

        System.out.println();
        System.out.println("========== MOZGATASI SZABALYOK ==========");
        System.out.println("Vizszintes jarmu:");
        System.out.println("  Pozitiv szam = jobbra");
        System.out.println("  Negativ szam = balra");
        System.out.println();
        System.out.println("Fuggoleges jarmu:");
        System.out.println("  Pozitiv szam = lefele");
        System.out.println("  Negativ szam = felfele");
        System.out.println();
        System.out.println("Pelda: 2 vagy -2");
        System.out.println("========================================");

        System.out.print("Hany mezot szeretnel lepni? ");

        String bemenet = scanner.nextLine().trim();

        try {
            int lepesszam = Integer.parseInt(bemenet);

            if (lepesszam == 0) {
                throw new IllegalArgumentException(
                        "A lepes nem lehet nulla!");
            }

            return lepesszam;

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Kerlek, egy ervenyes egesz szamot adj meg!");
        }
    }

    public boolean kerujjatekot() {

        while (true) {

            System.out.print("Valassz (1-2): ");

            String valasz = scanner.nextLine().trim();

            if (valasz.equals("1")) {
                uzenet("Uj jatek indul!");
                return true;
            }

            if (valasz.equals("2")) {
                uzenet("Koszonom, hogy jatszottal!");
                return false;
            }

            uzenet(
                    "Ervenytelen valasztas! "
                            + "Kerlek, 1-est vagy 2-est adj meg.");
        }
    }

    public void uzenet(String szoveg) {
        System.out.println(szoveg);
    }
}
