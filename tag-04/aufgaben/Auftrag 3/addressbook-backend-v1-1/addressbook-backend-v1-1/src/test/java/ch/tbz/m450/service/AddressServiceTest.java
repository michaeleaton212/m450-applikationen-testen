package ch.tbz.m450.service;

import ch.tbz.m450.repository.Address;
import ch.tbz.m450.repository.AddressRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AddressServiceTest {

    private AddressRepository repository;
    private AddressService service;
    private Address address;

    @BeforeEach
    void setUp() {
        repository = Mockito.mock(AddressRepository.class);
        service = new AddressService(repository);

        address = new Address(
                1, "Max", "Muster", "0791234567", new Date()
        );
    }

    @Test
    void testSave() {
        Mockito.when(repository.save(address)).thenReturn(address);

        assertEquals(address, service.save(address));

        Mockito.verify(repository).save(address);
    }

    @Test
    void testGetAll() {
        Address zweiteAdresse = new Address(
                2, "Peter", "Bauer", "0781234567", new Date()
        );

        Mockito.when(repository.findAll())
                .thenReturn(List.of(address, zweiteAdresse));

        assertEquals(
                List.of(zweiteAdresse, address),
                service.getAll()
        );
    }
}
