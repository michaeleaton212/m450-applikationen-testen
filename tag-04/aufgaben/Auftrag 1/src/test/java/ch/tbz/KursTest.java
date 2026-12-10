package ch.tbz;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class KursTest {
    @Test
    void kursHatFreienPlatz() {
        // Mockito.mock() erstellt eine nachgebildete Liste für den Test.
        List<?> teilnehmende = Mockito.mock(List.class);
        // Mit when(...).thenReturn(...) legen wir den Rückgabewert von size() fest.
        Mockito.when(teilnehmende.size()).thenReturn(2);

        Kurs kurs = new Kurs();
        assertTrue(kurs.hatFreienPlatz(teilnehmende, 3));
    }

    @Test
    void kursIstVoll() {
        List<?> teilnehmende = Mockito.mock(List.class);
        // Für den vollen Kurs liefert size() drei Teilnehmende.
        Mockito.when(teilnehmende.size()).thenReturn(3);

        Kurs kurs = new Kurs();
        assertFalse(kurs.hatFreienPlatz(teilnehmende, 3));
    }
}
