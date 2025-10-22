/** Clasa pentru Testarea Service-ului Client
 * @autor Popa Mihai
 * @version 10 Ianuarie 2024
 */

package com.example.farmarcie;

import com.example.farmarcie.model.Client;
import com.example.farmarcie.repository.ClientRepository;
import com.example.farmarcie.service.ClientService;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClientServiceTest {

    @Mock
    private ClientRepository clientRepository;

    @InjectMocks
    private ClientService clientService;

    @ParameterizedTest
    @CsvSource({
            "Jane, Doe, 0123456789, jane.doe@gmail.com",
            "John, Smith, 012345678, john.smith@example.com",
            "Alice, Johnson, 0123456787, alice.johnson@.com",
            " ,Doe, 0123456789, nothing@gmail.com"
    })
    void testAddClientSuccess(String nume, String prenume, String telefon, String email) {
        // Mocking repository methods
        when(clientRepository.checkMailExists(email)).thenReturn(false);

        // Act
        Client client = clientService.createClient(nume, prenume, telefon, email);
        clientService.addClient(client);

        // Assert
        assertNotNull(client, "Client should not be null");
        assertEquals(nume, client.getNume());
        assertEquals(prenume, client.getPrenume());
        assertEquals(telefon, client.getTelefon());
        assertEquals(email, client.getEmail());

        verify(clientRepository, times(1)).addClient(client);
    }
}
