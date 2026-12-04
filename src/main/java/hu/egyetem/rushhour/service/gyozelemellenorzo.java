
package hu.egyetem.rushhour.service;

import hu.egyetem.rushhour.model.jarmu;
import hu.egyetem.rushhour.model.jarmutulajdonos;
import hu.egyetem.rushhour.model.jatektabla;

public class gyozelemellenorzo {

    public boolean ellenoriz(
            jatektabla tabla,
            jarmutulajdonos jatekos) {

        if (tabla == null || jatekos == null) {
            throw new IllegalArgumentException(
                    "Ervenytelen bemenet!");
        }

        if (jatekos == jarmutulajdonos.SEMLEGES) {
            throw new IllegalArgumentException(
                    "Semleges jatekos nem nyerhet!");
        }

        for (jarmu jarmu : tabla.getjarmuvek()) {

            if (jarmu.isceljarmu()
                    && jarmu.gettulajdonos() == jatekos) {

                return false;
            }
        }

        return true;
    }
}
