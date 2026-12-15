package software.ulpgc.katas;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest {
    private final Person carlos = new Person("Carlos", LocalDate.of(2005, 4, 15));

    @Test void tiene19ElDiaAntesDeSuCumpleanos() {
        assertEquals(19, carlos.ageAt(LocalDate.of(2025, 4, 14)));
    }

    @Test void cumple20ElDiaDeSuCumpleanos() {
        assertEquals(20, carlos.ageAt(LocalDate.of(2025, 4, 15)));
    }

    @Test void rechazaNombreVacio() {
        assertThrows(IllegalArgumentException.class, () -> new Person(" ", LocalDate.of(2000, 1, 1)));
    }

    @Test void rechazaFechaFutura() {
        assertThrows(IllegalArgumentException.class, () -> new Person("A", LocalDate.now().plusDays(1)));
    }

    @Test void rechazaFechaNula() {
        assertThrows(IllegalArgumentException.class, () -> new Person("A", null));
    }
}