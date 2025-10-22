/**Clasa pentru Controllerul Comanda
 * @author Popa Mihai
 * @version 30 decembrie 2024
 */

package com.example.farmarcie.controller;

import com.example.farmarcie.service.ComandaService;
import com.example.farmarcie.service.DistribuitorService;
import com.example.farmarcie.service.MedicamentService;
import com.example.farmarcie.utils.CurrentUser;
import com.example.farmarcie.utils.ValidationResult;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.ArrayList;
import java.util.List;

import static com.example.farmarcie.utils.StringUtils.isEmpty;
import static com.example.farmarcie.utils.StringUtils.trimIfNotNull;

@Controller
@SessionAttributes("order")
public class ComandaController {

    private final ComandaService comandaService;
    private final DistribuitorService distribuitorService;
    private final MedicamentService medicamentService;

    public ComandaController(ComandaService comandaService,
                             DistribuitorService distribuitorService, MedicamentService medicamentService) {
        this.comandaService = comandaService;
        this.distribuitorService = distribuitorService;
        this.medicamentService = medicamentService;
    }

    @GetMapping("/view-comenzi")
    public String viewComenzi(Model model) {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }


        model.addAttribute("comenzi", comandaService.getComenzi());
        return "view_comenzi";
    }

    @PostMapping("/detalii-comanda")
    public String showDetaliiComanda() {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }


        return "search_comanda";
    }

    @PostMapping("/cautare_comanda")
    public String searchComanda(@RequestParam String cod,
                                Model model) {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }


        cod = trimIfNotNull(cod);

        String error = comandaService.existsComanda(cod);

        if (error != null) {
            model.addAttribute("error", error);
            return "search_comanda";
        } else {
            model.addAttribute("comanda", comandaService.getComanda(cod));
            return "detalii_comanda";
        }
    }

    @PostMapping("/adaugare-comanda")
    public String showAdaugareComanda() {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }

        return "adaugare_comanda";
    }

    @PostMapping("/selecteaza_distribuitor")
    public String selecteazaDistribuitor(@RequestParam String numeDistribuitor,
                                         Model model) {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }


        numeDistribuitor = trimIfNotNull(numeDistribuitor);

        if (isEmpty(numeDistribuitor)) {
            model.addAttribute("error", "Numele distribuitorului nu poate fi gol");
            return "adaugare_comanda";
        }

        int idDistribuitor = distribuitorService.getId(numeDistribuitor);
        if (idDistribuitor == -1) {
            model.addAttribute("error", "Distribuitorul nu exista");
            return "adaugare_comanda";
        }

        model.addAttribute("idDistribuitor", idDistribuitor);
        model.addAttribute("numeDistribuitor", numeDistribuitor);
        return "adauga_medicament_comanda";
    }

    @PostMapping("/adauga_medicament_comanda")
    public String adaugaMedicamentComanda(
            @RequestParam String idDistribuitor,
            @RequestParam String numeDistribuitor,
            @RequestParam(required = false) String numeMedicament,
            @RequestParam(required = false) String cantitate,
            @RequestParam(required = false) List<String> numeMedicamente,
            @RequestParam(required = false) List<Integer> cantitati,
            Model model) {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }


        // Initialize the lists if they are null
        if (numeMedicamente == null) numeMedicamente = new ArrayList<>();
        if (cantitati == null) cantitati = new ArrayList<>();

        // Trim inputs
        numeMedicament = trimIfNotNull(numeMedicament);
        cantitate = trimIfNotNull(cantitate);

        // Validate the medicament and quantity using the service
        ValidationResult validationResult = comandaService.validateMedicamentAndQuantity(numeMedicament,
                cantitate, numeMedicamente);

        if (!validationResult.isValid()) {
            model.addAttribute("error", validationResult.getErrorMessage());
            addOrderToModel(model, idDistribuitor, numeDistribuitor, numeMedicamente, cantitati);
            return "adauga_medicament_comanda";
        }

        // Add medicament to the lists if validation passed
        int cantitateInt = Integer.parseInt(cantitate);
        numeMedicamente.add(numeMedicament);
        cantitati.add(cantitateInt);

        addOrderToModel(model, idDistribuitor, numeDistribuitor, numeMedicamente, cantitati);

        return "adauga_medicament_comanda";
    }

    private void addOrderToModel(Model model, String idDistribuitor, String numeDistribuitor, List<String> numeMedicamente, List<Integer> cantitati) {
        model.addAttribute("numeDistribuitor", numeDistribuitor);
        model.addAttribute("idDistribuitor", idDistribuitor);
        model.addAttribute("numeMedicamente", numeMedicamente);
        model.addAttribute("cantitati", cantitati);
    }

    @PostMapping("/finalizeaza_comanda")
    public String finalizeazaComanda(
            @RequestParam int idDistribuitor,
            @RequestParam List<String> numeMedicamente,
            @RequestParam List<Integer> cantitati,
            Model model) {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }


        String error = comandaService.finalizeazaComanda(idDistribuitor, numeMedicamente, cantitati);

        if (error != null) {
            model.addAttribute("error", error);
            return "adauga_medicament_comanda";
        }

        return "comenzi";
    }

}
