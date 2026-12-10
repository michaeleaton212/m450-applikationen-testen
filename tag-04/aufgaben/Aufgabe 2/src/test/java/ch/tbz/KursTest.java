package ch.tbz;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class KursTest {
    @Test
    void kursHatFreienPlatz() {
        // mock() ersetzt hier die echte Liste.
        // Mit when() und thenReturn() bestimmen wir, was size() zurückgibt.
        List<?> teilnehmende = Mockito.mock(List.class);
        Mockito.when(teilnehmende.size()).thenReturn(2);

        Kurs kurs = new Kurs();
        assertTrue(kurs.hatFreienPlatz(teilnehmende, 3));
    }

    @Test
    void kursIstVoll() {
        List<?> teilnehmende = Mockito.mock(List.class);
        Mockito.when(teilnehmende.size()).thenReturn(3);

        Kurs kurs = new Kurs();
        assertFalse(kurs.hatFreienPlatz(teilnehmende, 3));
    }

    @Test
    void kursMitFake() {
        // Die FakeListe ist selbst geschrieben und zählt ihre Einträge selbst.
        List<?> teilnehmende = new FakeListe();

        Kurs kurs = new Kurs();
        assertTrue(kurs.hatFreienPlatz(teilnehmende, 3));
    }

    @Test
    void kursMitSpy() {
        // spy() merkt sich die Aufrufe. Die echten Methoden laufen weiter.
        List<String> teilnehmende = Mockito.spy(new ArrayList<>());

        teilnehmende.add("Max");
        teilnehmende.add("Peter");

        Kurs kurs = new Kurs();
        assertTrue(kurs.hatFreienPlatz(teilnehmende, 3));

        // verify() prüft, ob size() genau einmal aufgerufen wurde.
        Mockito.verify(teilnehmende).size();
    }
}
