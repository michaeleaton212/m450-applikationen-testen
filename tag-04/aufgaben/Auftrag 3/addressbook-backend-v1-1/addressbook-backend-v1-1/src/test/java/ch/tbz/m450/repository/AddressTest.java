package ch.tbz.m450.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AddressTest {

    private Address address;
    private Date date;

    @BeforeEach
    void setUp() {
        date = new Date();
        address = new Address(
                1, "Max", "Muster", "0791234567", date
        );
    }

    @Test
    void testAddress() {
        assertEquals(1, address.getId());
        assertEquals("Max", address.getFirstname());
        assertEquals("Muster", address.getLastname());
        assertEquals("0791234567", address.getPhonenumber());
        assertEquals(date, address.getRegistrationDate());
    }
}
