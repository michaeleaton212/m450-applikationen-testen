package com.example;

public class Exam {

    public static float note(float erzielt, float moeglich) {

        if (moeglich <= 0) {
            throw new IllegalArgumentException();
        }

        if (erzielt < 0) {
            throw new IllegalArgumentException();
        }

        if (erzielt > moeglich) {
            throw new IllegalArgumentException();
        }

        return (erzielt * 5) / moeglich + 1;
    }
}