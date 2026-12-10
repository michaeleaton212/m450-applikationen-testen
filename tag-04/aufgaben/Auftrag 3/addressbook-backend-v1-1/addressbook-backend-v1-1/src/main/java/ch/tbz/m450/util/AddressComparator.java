package ch.tbz.m450.util;

import ch.tbz.m450.repository.Address;
import java.util.Comparator;

public class AddressComparator implements Comparator<Address> {

    // Aufgabe 1: Comparator korrigiert, vergleicht Nachnamen.
    @Override
    public int compare(Address a1, Address a2) {
        return a1.getLastname().compareTo(a2.getLastname());
    }

    // Aufgabe 2: Vergleich nach Vorname hinzugefügt.
    public int compareFirstname(Address a1, Address a2) {
        return a1.getFirstname().compareTo(a2.getFirstname());
    }

    // Aufgabe 2: Vergleich nach ID hinzugefügt.
    public int compareId(Address a1, Address a2) {
        return Integer.compare(a1.getId(), a2.getId());
    }
}