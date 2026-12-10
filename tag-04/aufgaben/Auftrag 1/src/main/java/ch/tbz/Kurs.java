package ch.tbz;

import java.util.List;

public class Kurs {
    public boolean hatFreienPlatz(List<?> teilnehmende, int maxPlaetze) {
        return teilnehmende.size() < maxPlaetze;
    }
}
