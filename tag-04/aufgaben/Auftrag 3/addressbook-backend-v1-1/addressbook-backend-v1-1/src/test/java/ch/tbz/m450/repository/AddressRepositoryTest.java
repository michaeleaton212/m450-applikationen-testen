package ch.tbz.m450.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
class AddressRepositoryTest {

    @Autowired
    private AddressRepository repository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void testSaveAndFind() {
        Address address = new Address(
                1, "Max", "Muster", "0791234567", new Date()
        );

        repository.saveAndFlush(address);

        // So liest findById() wieder aus der Datenbank.
        entityManager.clear();

        Address result = repository.findById(address.getId()).orElseThrow();

        assertEquals("Max", result.getFirstname());
        assertEquals("Muster", result.getLastname());
    }
}
