/** Clasa pentru Controller-ul de Home
 * @author Popa Mihai
 * @version 28 Decembrie 2024
 */

package com.example.farmarcie.controller;

import com.example.farmarcie.utils.CurrentUser;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import javax.print.DocFlavor;

@Controller
public class HomeController {

    @PostMapping("/logout")
    public String logout() {
        CurrentUser.setCurrentUser(null);
        return "redirect:/login";
    }

    @GetMapping("/home")
    public String showHomePage() {
        return (CurrentUser.isCurrentUserNull()) ? "login" : (CurrentUser.isCurrentUserAdmin()
                ? "admin_home" : "non_admin_home");
    }

    @GetMapping("/angajati")
    public String showAngajatiPage() {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }


        return "angajati";
    }

    @GetMapping("/clienti")
    public String showClientiPage() {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        return "clienti";
    }

    @PostMapping("/medicamente")
    public String showMedicamentePage() {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        return "medicamente";
    }

    @PostMapping("/producatori")
    public String showProducatoriPage() {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }


        return "producatori";
    }

    @PostMapping("/distribuitori")
    public String showDistribuitoriPage() {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }


        return "distribuitori";
    }

    @GetMapping("/comenzi")
    public String showComenziPage() {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }

        return "comenzi";
    }

    @GetMapping("/vanzari")
    public String showVanzariPage() {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        return "vanzari";
    }

}
