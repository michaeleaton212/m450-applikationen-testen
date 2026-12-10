package ch.tbz.m450.controller;

import ch.tbz.m450.repository.Address;
import ch.tbz.m450.service.AddressService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AddressControllerTest {

    private AddressService service;
    private AddressController controller;
    private Address address;

    @BeforeEach
    void setUp() {
        // Simuliert den Service ohne Datenbankzugriff.
        service = Mockito.mock(AddressService.class);
        controller = new AddressController(service);
        address = new Address();
    }

    @Test
    void testCreateAddress() {
        Mockito.when(service.save(address)).thenReturn(address);

        var response = controller.createAddress(address);

        assertEquals(201, response.getStatusCode().value());
        assertEquals(address, response.getBody());
    }

    @Test
    void testNotFound() {
        Mockito.when(service.getAddress(99))
                .thenReturn(Optional.empty());

        var response = controller.getAddress(99);

        assertEquals(404, response.getStatusCode().value());
    }
}
