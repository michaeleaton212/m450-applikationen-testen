package ch.tbz.m450.util;

import ch.tbz.m450.repository.Address;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class AddressComparatorTest {

    Address a1;
    Address a2;
    AddressComparator comparator;

    // Erstellt vor jedem Test zwei neue Adressen.
    @BeforeEach
    void setUp() {
        a1 = new Address(2, "Peter", "Bauer", "", null);
        a2 = new Address(1, "Max", "Muster", "", null);

        comparator = new AddressComparator();
    }

    // Aufgabe 1: Überprüft den Vergleich der Nachnamen.
    @Test
    void testLastname() {
        // Der Spy nutzt die echte Adresse und merkt sich ihre Aufrufe.
        Address adresse = Mockito.spy(a1);

        assertTrue(comparator.compare(adresse, a2) < 0);
        Mockito.verify(adresse).getLastname();
        assertEquals(0, comparator.compare(a1, a1));
    }

    // Aufgabe 2: Testet die beiden neuen Vergleichsmethoden.
    @Test
    void testNewAttributes() {
        assertTrue(comparator.compareFirstname(a1, a2) > 0);
        assertTrue(comparator.compareId(a1, a2) > 0);
    }
}
