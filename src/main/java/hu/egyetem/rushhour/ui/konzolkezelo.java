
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

    public void uzenet(String szoveg) {
        System.out.println(szoveg);
    }
}
