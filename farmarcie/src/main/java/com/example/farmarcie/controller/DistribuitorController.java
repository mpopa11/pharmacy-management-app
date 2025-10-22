/** Clasa pentru Controller-ul Distribuitor
 * @author Popa Mihai
 * @version 29 decembrie 2024
 */

package com.example.farmarcie.controller;

import com.example.farmarcie.service.DistribuitorService;
import com.example.farmarcie.utils.CurrentUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DistribuitorController {
    private final DistribuitorService distribuitorService;

    public DistribuitorController(DistribuitorService distribuitorService) {
        this.distribuitorService = distribuitorService;
    }

    @GetMapping("/view-distribuitor")
    public String viewDistribuitorPage(Model model) {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }

        model.addAttribute("distribuitori", distribuitorService.getAllDistribuitori());
        return "view_distribuitor";
    }

    @PostMapping("/adaugare-distribuitor")
    public String showAddDistribuitorPage() {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }

        return "adaugare_distribuitor";
    }

    @PostMapping("/adaugare_distribuitor")
    public String addDistribuitor(@RequestParam String nume,
                                @RequestParam String telefon,
                                @RequestParam String email,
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

        String error = distribuitorService.addDistribuitor(nume, telefon,
                email, oras, strada, numar);

        if (error != null) {
            model.addAttribute("error", error);
            return "adaugare_distribuitor";
        }

        return "distribuitori";
    }

}
