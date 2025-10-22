/** Clasa pentru Controller-ul Vanzare
 * @author Popa Mihai
 * @version 30 decembrie 2024
 */

package com.example.farmarcie.controller;

import com.example.farmarcie.service.ClientService;
import com.example.farmarcie.service.VanzareService;
import com.example.farmarcie.utils.CurrentUser;
import com.example.farmarcie.utils.ValidationResult;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

import static com.example.farmarcie.utils.StringUtils.isEmpty;
import static com.example.farmarcie.utils.StringUtils.trimIfNotNull;

@Controller
public class VanzareController {

    private final VanzareService vanzareService;
    private final ClientService clientService;

    public VanzareController(VanzareService vanzareService, ClientService clientService) {
        this.vanzareService = vanzareService;
        this.clientService = clientService;
    }

    @GetMapping("/view-vanzari")
    public String viewComenzi(Model model) {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        model.addAttribute("bonuri", vanzareService.getVanzari());
        return "view_vanzari";
    }

    @PostMapping("/detalii-vanzare")
    public String showDetaliiVanzare() {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        return "search_vanzare";
    }

    @PostMapping("/cautare_bon")
    public String searchVanzare(@RequestParam String cod,
                                Model model) {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        cod = trimIfNotNull(cod);

        String error = vanzareService.existsBon(cod);

        if (error != null) {
            model.addAttribute("error", error);
            return "search_vanzare";
        }

        model.addAttribute("bon", vanzareService.getBon(cod));
        return "detalii_vanzare";
    }

    @PostMapping("/adaugare-vanzare")
    public String addVanzare() {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        return "adaugare_vanzare";
    }

    @PostMapping("/selecteaza_client")
    public String selectClient(@RequestParam String codClient, Model model) {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        codClient = trimIfNotNull(codClient);

        // Check the client only if codClient is NOT empty
        if (!isEmpty(codClient)) {
            int idClient = clientService.getId(codClient);
            if (idClient == -1) {
                model.addAttribute("error", "Clientul cu codul " + codClient + " nu există!");
                return "adaugare_vanzare";
            }
        }

        // Add codClient to the model
        model.addAttribute("codClient", codClient);
        return "adauga_medicament_vanzare";
    }

    @PostMapping("/adauga_medicament_vanzare")
    public String addMedicamentVanzare(@RequestParam String codClient,
                                       @RequestParam(required = false) String numeMedicament,
                                       @RequestParam(required = false) String cantitate,
                                       @RequestParam(required = false)  List<String> numeMedicamente,
                                       @RequestParam(required = false) List<Integer> cantitati,
                                        Model model) {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        // Initialize the lists if they are null
        if (numeMedicamente == null) numeMedicamente = new ArrayList<>();
        if (cantitati == null) cantitati = new ArrayList<>();

        ValidationResult result = vanzareService.validateMedicamentAndQuantity(numeMedicament, cantitate, numeMedicamente);

        if (!result.isValid()) {
            model.addAttribute("error", result.getErrorMessage());
            addOrderToModel(model, codClient, numeMedicamente, cantitati);
            return "adauga_medicament_vanzare";
        }

        // Trim inputs
        numeMedicament = trimIfNotNull(numeMedicament);
        cantitate = trimIfNotNull(cantitate);

        int cantitateInt = Integer.parseInt(cantitate);
        numeMedicamente.add(numeMedicament);
        cantitati.add(cantitateInt);

        addOrderToModel(model, codClient, numeMedicamente, cantitati);
        return "adauga_medicament_vanzare";

    }

    private void addOrderToModel(Model model, String codClient, List<String> numeMedicamente, List<Integer> cantitati) {
        model.addAttribute("codClient", codClient);
        model.addAttribute("numeMedicamente", numeMedicamente);
        model.addAttribute("cantitati", cantitati);
    }

    @PostMapping("/finalizeaza_vanzare")
    public String finalizeVanzare(@RequestParam String codClient,
                                  @RequestParam List<String> numeMedicamente,
                                  @RequestParam List<Integer> cantitati,
                                  Model model) {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        String error = vanzareService.finalizeazaVanzare(codClient, numeMedicamente, cantitati);

        if (error != null) {
            model.addAttribute("error", error);
            return "adauga_medicament_vanzare";
        }

        return "vanzari";
    }

}
