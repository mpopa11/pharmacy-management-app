/** Clasa pentru Testarea Controller-ului Client
 * @autor Popa Mihai
 * @version 10 Ianuarie 2024
 */

package com.example.farmarcie;

import com.example.farmarcie.controller.ClientController;
import com.example.farmarcie.model.Client;
import com.example.farmarcie.model.User;
import com.example.farmarcie.service.ClientService;
import com.example.farmarcie.service.UserService;
import com.example.farmarcie.utils.CurrentUser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class ClientControllerTest {

    private MockMvc mockMvc;

    @Mock
    private ClientService clientService;

    @Mock
    private UserService userService;


    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        User userAdmin = new User();
        userAdmin.setUsername("mihai.popa");
        userAdmin.setPassword("admin");
        when(userService.authenticateUser("mihai.popa", "admin")).thenReturn(userAdmin);

        CurrentUser.setCurrentUser(userAdmin);

        // Initialize mockMvc with the controller being tested
        ClientController clientController = new ClientController(clientService);
        mockMvc = MockMvcBuilders.standaloneSetup(clientController).build();

    }
    @ParameterizedTest
    @CsvSource({
            "John, Doe, 0712345678, john.doe@example.com", // Valid input
            "Jane, Smith, 0712345679, jane.smith@example.com", // Valid input
    })
    void testAddClientWithMultipleInputs(String firstName, String lastName, String phone, String email) throws Exception {
        if (!phone.matches("0[0-9]{9}")) {
            doThrow(new IllegalArgumentException("Numarul de telefon trebuie sa inceapa cu 0 si sa contina 10 cifre."))
                    .when(clientService).addClient(any(Client.class));

            // Perform the POST request with invalid phone number
            mockMvc.perform(post("/adaugare_client")
                            .param("nume", firstName)
                            .param("prenume", lastName)
                            .param("telefon", phone)
                            .param("mail", email))
                    .andExpect(status().is3xxRedirection()); // Optional

            // Verify that the service was called, and the exception was thrown
            verify(clientService, times(1)).addClient(any(Client.class));

        } else {
            // Mock successful behavior for valid input
            when(clientService.createClient(firstName, lastName, phone, email))
                    .thenReturn(new Client(0, "CL001", firstName, lastName, phone, email, 0.0, 0.0f));

            // Perform the POST request with valid inputs
            mockMvc.perform(post("/adaugare_client")
                            .param("nume", firstName)
                            .param("prenume", lastName)
                            .param("telefon", phone)
                            .param("mail", email))
                    .andExpect(status().is3xxRedirection())
                    .andExpect(redirectedUrl("/clienti"));

            // Verify that the client was added
            verify(clientService, times(1)).addClient(any(Client.class));
        }
    }

}