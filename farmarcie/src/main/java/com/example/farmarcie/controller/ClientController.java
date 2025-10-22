/** Clasa pentru Controller-ul Client
 * @author Popa Mihai
 * @version 27 Decembrie 2024
 */
package com.example.farmarcie.controller;

import com.example.farmarcie.model.Client;
import com.example.farmarcie.service.ClientService;
import com.example.farmarcie.utils.CurrentUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import static com.example.farmarcie.utils.StringUtils.trimIfNotNull;

@Controller
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @PostMapping("/adaugare-client")
    public String showAddClientForm() {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        return "adaugare_client";
    }

    @PostMapping("/stergere-client")
    public String showDeleteClientForm() {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        return "stergere_client";
    }

    @GetMapping("/view-clienti")
    public String showViewClientForm(Model model) {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        model.addAttribute("clienti", clientService.getAllClienti());
        return "view_client";
    }

    @PostMapping("/confirmare_stergere_client")
    public String confirmDeleteClient(@RequestParam String codClient, Model model) {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        codClient = trimIfNotNull(codClient);
        if (!clientService.isValidClientId(codClient)) {
            model.addAttribute("error", "Clientul cu id-ul " + codClient + " nu exista.");
            return "stergere_client";
        }
        model.addAttribute("codClient", codClient);
        return "confirmare_stergere_client";
    }

    @PostMapping("/stergere_client_final")
    public String deleteClientFinal(@RequestParam String codClient) {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }
        clientService.deleteClient(codClient);
        return "redirect:/view-clienti";
    }

    @PostMapping("/adaugare_client")
    public String addClient(@RequestParam String nume,
                            @RequestParam String prenume,
                            @RequestParam String telefon,
                            @RequestParam String mail,
                            Model model) {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        nume = trimIfNotNull(nume);
        prenume = trimIfNotNull(prenume);
        telefon = trimIfNotNull(telefon);
        mail = trimIfNotNull(mail);

        try {
            Client client = clientService.createClient(nume, prenume, telefon, mail);
            clientService.addClient(client);
            return "redirect:/clienti";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            return "adaugare_client";
        }
    }
}