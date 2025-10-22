/** Clasa pentru Controller-ul de Statistici
 * @author Popa Mihai
 *  @version 9 Ianuarie 2024
 */


package com.example.farmarcie.controller;

import com.example.farmarcie.service.StatisticiService;
import com.example.farmarcie.utils.CurrentUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StatisticiController {

    private final StatisticiService statisticiService;

    public StatisticiController(StatisticiService statisticiService) {
        this.statisticiService = statisticiService;
    }

    @GetMapping("/statistici")
    public String showStatisticiFinanciarePage(Model model) {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }

        model.addAttribute("moneyMadeToday", statisticiService.getMoneyMadeToday());
        model.addAttribute("moneyMadeThisMonth", statisticiService.getMoneyMadeThisMonth());
        model.addAttribute("moneyMadeThisYear", statisticiService.getMoneyMadeThisYear());

        model.addAttribute("moneySpentToday", statisticiService.getMoneySpentToday());
        model.addAttribute("moneySpentThisMonth", statisticiService.getMoneySpentThisMonth());
        model.addAttribute("moneySpentThisYear", statisticiService.getMoneySpentThisYear());

        model.addAttribute("profitToday", statisticiService.getMoneyMadeToday()
                - statisticiService.getMoneySpentToday());
        model.addAttribute("profitThisMonth", statisticiService.getMoneyMadeThisMonth()
                - statisticiService.getMoneySpentThisMonth());
        model.addAttribute("profitThisYear", statisticiService.getMoneyMadeThisYear()
                - statisticiService.getMoneySpentThisYear());

        model.addAttribute("bestPerformingProducers", statisticiService.getBestPerformingProducers());

        model.addAttribute("medicamentStatistics", statisticiService.getMedicamentStatisticsForCurrentYear());

        model.addAttribute("clientSpendingDetails", statisticiService.getClientSpendingDetails());

        model.addAttribute("angajatiCommandDetails", statisticiService.getAngajatiCommandDetails());

        model.addAttribute("angajatiVanzariDetails", statisticiService.getAngajatiVanzariDetails());

        return "statistici";
    }
}
