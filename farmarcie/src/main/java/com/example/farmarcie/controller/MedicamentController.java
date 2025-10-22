/** Clasa pentru Controller-ul de Medicament
 * @author Popa Mihai
 * @version 29 Decembrie 2024
 */

package com.example.farmarcie.controller;

import com.example.farmarcie.service.MedicamentService;
import com.example.farmarcie.utils.CurrentUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class MedicamentController {

    private final MedicamentService medicamentService;

    public MedicamentController(MedicamentService medicamentService) {
        this.medicamentService = medicamentService;
    }

    @GetMapping("/view-medicamente")
    public String viewMedicamente(Model model) {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        model.addAttribute("medicamente", medicamentService.getMedicamente());
        return "view_medicamente";
    }

    @GetMapping("/view-stoc")
    public String viewStoc(Model model) {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        model.addAttribute("stocuri", medicamentService.getStocuri());
        return "view_stocuri";
    }

    @PostMapping("/adaugare-medicament")
    public String showAddMedicamentPage() {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        return "adaugare_medicament";
    }

    @PostMapping("/adaugare_medicament")
    public String addMedicament(@RequestParam String nume,
                                @RequestParam String substanta_activa,
                                @RequestParam String forma,
                                @RequestParam String doza,
                                @RequestParam String pret,
                                @RequestParam String producator,
                                Model model) {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        String error = medicamentService.validateAndAddMedicament(nume, substanta_activa, forma, doza, pret, producator);
        if (error != null) {
            model.addAttribute("error", error);
            return "adaugare_medicament";
        }
        return "medicamente";
    }

    @PostMapping("/cautare-medicamente")
    public String showCautareMedicamentePage() {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        return "cautare_medicamente";
    }

    @PostMapping("/cautare_medicamente")
    public String cautareMedicamente(@RequestParam String nume,
                                     @RequestParam String substanta_activa,
                                     @RequestParam String forma,
                                     @RequestParam String doza,
                                     Model model) {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        // Validate and parse 'doza'
        Integer dozaInt = null;
        if (doza != null && !doza.isEmpty()) {
            try {
                dozaInt = Integer.parseInt(doza);
                if (dozaInt <= 0) {
                    model.addAttribute("error", "Doza trebuie sa fie un numar pozitiv.");
                    return "cautare_medicamente";
                }
            } catch (NumberFormatException e) {
                model.addAttribute("error", "Doza trebuie sa fie un numar valid.");
                return "cautare_medicamente";
            }
        }


        model.addAttribute("stocuri",
                medicamentService.validateAndCautareMedicamente(nume, substanta_activa, forma, dozaInt != null ? dozaInt : 0));


        return "view_medicamente_cautate";
    }


    @PostMapping("/change-price")
    public String showChangePricePage() {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        return "change_price";
    }

    @PostMapping("/change_price")
    public String changePrice(@RequestParam String nume,
                              @RequestParam String pret,
                              Model model) {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        String error = medicamentService.validateAndChangePrice(nume, pret);
        if (error != null) {
            model.addAttribute("error", error);
            return "change_price";
        }
        return "medicamente";
    }

    @PostMapping("/eliminare-medicament")
    public String showEliminareMedicamentPage() {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        return "eliminare_medicament";
    }

    @PostMapping("/eliminare_medicament")
    public String eliminareMedicament(@RequestParam String nume,
                                      Model model) {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        String error = medicamentService.validateAndPrepareEliminareMedicament(nume);
        if (error != null) {
            model.addAttribute("error", error);
            return "eliminare_medicament";
        }
        model.addAttribute("nume", nume);
        return "confirmare_eliminare_medicament";
    }

    @PostMapping("/eliminare-medicament-final")
    public String confirmareEliminareMedicament(@RequestParam String nume) {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        medicamentService.eliminateMedicament(nume);
        return "medicamente";
    }

    @PostMapping("/remove-old-empty-stock")
    public String removeOldStock() {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        medicamentService.removeStoc();
        return "medicamente";
    }
}