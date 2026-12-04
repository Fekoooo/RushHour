
package hu.egyetem.rushhour.service;

import hu.egyetem.rushhour.model.jatekos;
import hu.egyetem.rushhour.model.jatektabla;
import hu.egyetem.rushhour.model.jarmutulajdonos;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class jatekvezerlotest {

    private jatekvezerlo letrehozvezerlo() {
        jatektabla tabla = new jatektabla(6, 6);
        jatekos ember = new jatekos("Ember", false);
        jatekos gep = new jatekos("Gep", true);

        return new jatekvezerlo(tabla, ember, gep);
    }

    @Test
    public void konstruktorNullTablaEsetenHibatDob() {
        jatekos ember = new jatekos("Ember", false);
        jatekos gep = new jatekos("Gep", true);

        assertThrows(
                IllegalArgumentException.class,
                () -> new jatekvezerlo(null, ember, gep)
        );
    }

    @Test
    public void konstruktorNullEmberEsetenHibatDob() {
        jatektabla tabla = new jatektabla(6, 6);
        jatekos gep = new jatekos("Gep", true);

        assertThrows(
                IllegalArgumentException.class,
                () -> new jatekvezerlo(tabla, null, gep)
        );
    }

    @Test
    public void konstruktorNullGepEsetenHibatDob() {
        jatektabla tabla = new jatektabla(6, 6);
        jatekos ember = new jatekos("Ember", false);

        assertThrows(
                IllegalArgumentException.class,
                () -> new jatekvezerlo(tabla, ember, null)
        );
    }

    @Test
    public void kezdetiAllapotEllenorzese() {
        jatekvezerlo vezerlo = letrehozvezerlo();

        assertTrue(vezerlo.isemberikorkovetkezik());
        assertFalse(vezerlo.isjatekvege());
        assertEquals(
                jarmutulajdonos.SEMLEGES,
                vezerlo.getgyoztes()
        );
    }

    @Test
    public void tablaVisszaadasa() {
        jatekvezerlo vezerlo = letrehozvezerlo();

        assertNotNull(vezerlo.gettabla());
        assertEquals(6, vezerlo.gettabla().getsorok());
        assertEquals(6, vezerlo.gettabla().getoszlopok());
    }

    @Test
    public void emberVisszaadasa() {
        jatekvezerlo vezerlo = letrehozvezerlo();

        assertNotNull(vezerlo.getember());
        assertEquals("Ember", vezerlo.getember().getnev());
    }

    @Test
    public void gepVisszaadasa() {
        jatekvezerlo vezerlo = letrehozvezerlo();

        assertNotNull(vezerlo.getgep());
        assertEquals("Gep", vezerlo.getgep().getnev());
    }

    @Test
    public void nemLetezoJarmuEsetenHibatDob() {
        jatekvezerlo vezerlo = letrehozvezerlo();

        assertThrows(
                IllegalArgumentException.class,
                () -> vezerlo.emberilepes("NINCS", 1)
        );
    }

    @Test
    public void nullAzonositoEsetenHibatDob() {
        jatekvezerlo vezerlo = letrehozvezerlo();

        assertThrows(
                IllegalArgumentException.class,
                () -> vezerlo.emberilepes(null, 1)
        );
    }

    @Test
    public void gepiLepesNemEngedelyezettEmberiKorben() {
        jatekvezerlo vezerlo = letrehozvezerlo();

        assertThrows(
                IllegalStateException.class,
                vezerlo::gepilepes
        );
    }
}
