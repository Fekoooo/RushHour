package hu.egyetem.rushhour.service;

import hu.egyetem.rushhour.model.jarmu;
import hu.egyetem.rushhour.model.jarmuirany;
import hu.egyetem.rushhour.model.jatektabla;

public class palyaellenorzo {

    public boolean ellenoriz(jatektabla tabla) {

        if (tabla == null) {
            return false;
        }

        for (jarmu jarmu : tabla.getjarmuvek()) {

            if (jarmu.getsor() < 0 || jarmu.getoszlop() < 0) {
                return false;
            }

            if (jarmu.getirany() == jarmuirany.VIZSZINTES) {

                if (jarmu.getsor() >= tabla.getsorok()
                        || jarmu.getoszlop() + jarmu.gethossz() > tabla.getoszlopok()) {
                    return false;
                }

            } else if (jarmu.getirany() == jarmuirany.FUGGOLEGES) {

                if (jarmu.getoszlop() >= tabla.getoszlopok()
                        || jarmu.getsor() + jarmu.gethossz() > tabla.getsorok()) {
                    return false;
                }
            }
        }

        return true;
    }
}