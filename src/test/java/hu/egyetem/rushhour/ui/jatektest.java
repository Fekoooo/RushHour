
package hu.egyetem.rushhour.ui;

import hu.egyetem.rushhour.service.jatekvezerlo;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class jatektest {

    @Test
    public void konstruktorNullVezerloEsetenHibatDob() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new jatek(null)
        );
    }
}
