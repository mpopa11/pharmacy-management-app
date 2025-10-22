/** Clasa pentru Controller-ul Producator
 * @author Popa Mihai
 * @version 29 december 2024
 */

package com.example.farmarcie.controller;

import com.example.farmarcie.service.ProducatorService;
import com.example.farmarcie.utils.CurrentUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProducatorController {
    private final ProducatorService producatorService;

    public ProducatorController(ProducatorService producatorService) {
        this.producatorService = producatorService;
    }

    @GetMapping("/view-producator")
    public String viewProducatorPage(Model model) {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }

        model.addAttribute("producatori", producatorService.getAllProducatori());
        return "view_producator";
    }

    @PostMapping("/adaugare-producator")
    public String showAddProducatorPage() {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }

        return "adaugare_producator";
    }

    @PostMapping("/adaugare_producator")
    public String addProducator(@RequestParam String nume,
                                @RequestParam String telefon,
                                @RequestParam String email,
                                @RequestParam String tara,
                                @RequestParam String oras,
                                @RequestParam String strada,
                                @RequestParam String numar,
                                Model model) {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }

        String error = producatorService.addProducator(nume, telefon, email, tara, oras, strada, numar);

        if (error != null) {
            model.addAttribute("error", error);
            return "adaugare_producator";
        }

        return "producatori";
    }


}
