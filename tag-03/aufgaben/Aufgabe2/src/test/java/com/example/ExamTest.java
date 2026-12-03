package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExamTest {

    @Test
    void testDivisionDurchNull() {
        assertThrows(IllegalArgumentException.class,
                () -> Exam.note((byte) 10, (byte) 0));
    }

    @Test
    void testNegativePunkte() {
        assertThrows(IllegalArgumentException.class,
                () -> Exam.note((byte) -5, (byte) 20));
    }

    @Test
    void testZuVielePunkte() {
        assertThrows(IllegalArgumentException.class,
                () -> Exam.note((byte) 25, (byte) 20));
    }

    @Test
    void testMaximalePunktzahl() {
        assertEquals(6.0f, Exam.note((byte) 20, (byte) 20));
    }

    @Test
    void testDezimalzahlen() {
        assertDoesNotThrow(() ->
                Exam.class.getMethod("note", float.class, float.class));
    }
}