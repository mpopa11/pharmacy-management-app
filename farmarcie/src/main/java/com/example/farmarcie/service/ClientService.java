/** Clasa pentru Service-ul Client
 * @author Popa Mihai
 * @version 29 Decembrie 2024
 */
package com.example.farmarcie.service;

import com.example.farmarcie.model.Client;
import com.example.farmarcie.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public List<Client> getAllClienti() {
        return clientRepository.getAllClienti();
    }

    public void deleteClient(String codClient) {
        if (!isValidClientId(codClient)) {
            throw new IllegalArgumentException("Clientul cu id-ul " + codClient + " nu exista.");
        }
        clientRepository.deleteClient(codClient);
    }

    public boolean isValidClientId(String codClient) {
        return codClient != null && clientRepository.checkClientIdExists(codClient.trim());
    }

    public void addClient(Client client) {
        if (clientRepository.checkMailExists(client.getEmail())) {
            throw new IllegalArgumentException("Adresa de email " + client.getEmail() + " exista deja.");
        }
        clientRepository.addClient(client);
    }

    public String generateNextClientId() {
        Integer maxId = clientRepository.getMaxClientId();
        return "CL" + String.format("%03d", (maxId == null ? 1 : maxId + 1));
    }

    public Client createClient(String nume, String prenume, String telefon, String mail) {
        validateClientFields(nume, prenume, telefon, mail);
        String codClient = generateNextClientId();
        return new Client(0, codClient, nume.trim(), prenume.trim(), telefon.trim(), mail.trim(), 0, 0);
    }

    private void validateClientFields(String nume, String prenume, String telefon, String mail) {
        if (nume == null || nume.trim().isEmpty()) {
            throw new IllegalArgumentException("Numele este obligatoriu.");
        }
        if (prenume == null || prenume.trim().isEmpty()) {
            throw new IllegalArgumentException("Prenumele este obligatoriu.");
        }
        if (telefon == null || !telefon.matches("0[0-9]{9}")) {
            throw new IllegalArgumentException("Numarul de telefon trebuie sa inceapa cu 0 si sa contina 10 cifre.");
        }
        if (mail == null || !mail.matches("^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$")) {
            throw new IllegalArgumentException("Adresa de email nu este valida.");
        }
    }

    public Integer getId(String codClient) {
        return clientRepository.getId(codClient);
    }

    public float getDiscount(String codClient) {
        return clientRepository.getDiscount(codClient);
    }


}
