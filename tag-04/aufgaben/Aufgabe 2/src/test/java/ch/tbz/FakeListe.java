package ch.tbz;

import java.util.AbstractList;

class FakeListe extends AbstractList<String> {

    private final String[] namen = {"Max", "Peter"};

    @Override
    public String get(int index) {
        return namen[index];
    }

    @Override
    public int size() {
        return namen.length;
    }
}