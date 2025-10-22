/** Clasa pentru Controller-ul de Angajat
 * @author Popa Mihai
 * @version 27 Decembrie 2024
 */

package com.example.farmarcie.controller;

import com.example.farmarcie.model.Angajat;
import com.example.farmarcie.service.AngajatService;
import com.example.farmarcie.utils.CurrentUser;
import com.example.farmarcie.utils.Sex;
import com.example.farmarcie.utils.PasswordUtil;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Objects;

import static com.example.farmarcie.utils.CurrentUser.currentUser;

@Controller
public class AngajatController {

    private final AngajatService angajatService;

    public AngajatController(AngajatService angajatService) {
        this.angajatService = angajatService;
    }

    @PostMapping("/adaugare-angajat")
    public String adagareAngajat() {
        return "redirect:/add_employee";
    }

    @PostMapping("/stergere-angajat")
    public String eliminareAngajat() {
        return "redirect:/delete_employee";
    }

    @GetMapping("/add_employee")
    public String showAddEmployeePage() {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }

        return "add_employee";
    }

    @PostMapping("/add-employee")
    public String addEmployee(@RequestParam(required = false) String nume,
                              @RequestParam(required = false) String prenume,
                              @RequestParam(required = false) String username,
                              @RequestParam(required = false) String parola,
                              @RequestParam(required = false) Boolean isAdmin,
                              @RequestParam(required = false) String cnp,
                              @RequestParam(required = false) String sex,
                              @RequestParam(required = false) String oras,
                              @RequestParam(required = false) String strada,
                              @RequestParam(required = false) String numar,
                              @RequestParam(required = false) String telefon,
                              @RequestParam(required = false) String dataNasterii,
                              @RequestParam(required = false) String salariu,
                              Model model) {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }

        nume = nume != null ? nume.trim() : null;
        prenume = prenume != null ? prenume.trim() : null;
        username = username != null ? username.trim() : null;
        parola = parola != null ? parola.trim() : null;
        cnp = cnp != null ? cnp.trim() : null;
        sex = sex != null ? sex.trim() : null;
        oras = oras != null ? oras.trim() : null;
        strada = strada != null ? strada.trim() : null;
        numar = numar != null ? numar.trim() : null;
        telefon = telefon != null ? telefon.trim() : null;
        dataNasterii = dataNasterii != null ? dataNasterii.trim() : null;
        salariu = salariu != null ? salariu.trim() : null;


        // Check "nume"
        if (nume == null || nume.isEmpty()) {
            model.addAttribute("error", "Numele nu poate fi gol.");
            return "add_employee";
        }

        // Check "prenume"
        if (prenume == null || prenume.isEmpty()) {
            model.addAttribute("error", "Prenumele nu poate fi gol.");
            return "add_employee";
        }

        // Check "username"
        if (username == null || username.isEmpty()) {
            model.addAttribute("error", "Username-ul nu poate fi gol.");
            return "add_employee";
        }

        // Check if username already exists
        if (angajatService.findByUsername(username).isPresent()) {
            model.addAttribute("error", "Username-ul deja exista.");
            return "add_employee";
        }

        // Check "parola" (password complexity)
        if (parola == null || parola.isEmpty()) {
            model.addAttribute("error", "Parola nu poate fi goala.");
            return "add_employee";
        }
        if (!parola.matches("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&*(){}\\[\\]<>\\-_?/=|~.])(?=\\S+$).{8,}$")) {
            model.addAttribute("error", "Parola trebuie să aibă minim 8 caractere," +
                    " să includă o literă mare, o literă mică," +
                    " o cifră și un caracter special" +
                    " (de exemplu: !, @, #, $, %, ^, &, *, (, ), {, }, [, ], <, >, -, _, ?, /, =, |, ~, .).");
            return "add_employee";
        }

        // Check "cnp"
        if (cnp == null || cnp.isEmpty()) {
            model.addAttribute("error", "CNP-ul nu poate fi gol.");
            return "add_employee";
        }

        // Convert CNP to Long and validate length and format
        Long cnpLong = null;
        try {
            cnpLong = Long.parseLong(cnp); // Convert from String to Long
            if (cnp.length() != 13 || !cnp.matches("\\d{13}")) {
                model.addAttribute("error", "CNP-ul trebuie să aibă exact 13 cifre.");
                return "add_employee";
            }
        } catch (NumberFormatException e) {
            model.addAttribute("error", "CNP-ul trebuie să conțină doar cifre.");
            return "add_employee";
        }

        // Check if CNP exists
        if (angajatService.findByCnp(cnpLong).isPresent()) {
            model.addAttribute("error", "CNP-ul introdus există deja.");
            return "add_employee";
        }

        // Validate CNP matches date of birth and sex (same logic as before)
        if (dataNasterii != null && !dataNasterii.isEmpty()) {
            try {
                LocalDate birthDate = LocalDate.parse(dataNasterii);
                String year = String.valueOf(birthDate.getYear()).substring(2); // Last two digits of the year
                String month = String.format("%02d", birthDate.getMonthValue()); // Month in 2 digits
                String day = String.format("%02d", birthDate.getDayOfMonth()); // Day in 2 digits

                char sexIndicator = cnp.charAt(0);
                String yearFromCNP = cnp.substring(1, 3);
                String monthFromCNP = cnp.substring(3, 5);
                String dayFromCNP = cnp.substring(5, 7);

                boolean isValidDate = year.equals(yearFromCNP) && month.equals(monthFromCNP) && day.equals(dayFromCNP);

                boolean isValidSex = (sex.equalsIgnoreCase("M") && (sexIndicator == '1'
                        || sexIndicator == '3' || sexIndicator == '5')) ||
                        (sex.equalsIgnoreCase("F") && (sexIndicator == '2'
                                || sexIndicator == '4' || sexIndicator == '6'));

                if (!isValidDate || !isValidSex) {
                    model.addAttribute("error", "CNP-ul nu corespunde cu restul datelor.");
                    return "add_employee";
                }
            } catch (DateTimeParseException e) {
                model.addAttribute("error", "Formatul datei este invalid");
                return "add_employee";
            }
        } else {
            model.addAttribute("error", "Data nasterii nu poate fi goala");
            return "add_employee";
        }

        // Check "sex"
        if (sex == null || sex.isEmpty()) {
            model.addAttribute("error", "Sexul nu poate fi gol.");
            return "add_employee";
        }

        // Validate sex: must be "M" or "F" (case-insensitive)
        if (!sex.equalsIgnoreCase("M") && !sex.equalsIgnoreCase("F")) {
            model.addAttribute("error", "Valoarea pentru pentru Sex poate fi doar 'M' sau 'F'.");
            return "add_employee";
        }

        // Validate "telefon": numeric and starts with '0'
        if (telefon != null && !telefon.isEmpty()) {
            if (!telefon.matches("^0\\d{9}$")) { // Starts with 0 and followed by 9 digits
                model.addAttribute("error", "Numarul de telefon trebuie sa fie format din 10 cifre" +
                        " si sa inceapa cu 0.");
                return "add_employee";
            }
        }

        // Check "salariu"
        if (salariu == null || salariu.isEmpty()) {
            model.addAttribute("error", "Salariul nu poate fi gol.");
            return "add_employee";
        }

        // Convert salariu to int
        int salariuInt = 0;
        try {
            salariuInt = Integer.parseInt(salariu); // Convert from String to int
            if (salariuInt < 0) {
                model.addAttribute("error", "Salariul trebuie sa fie pozitiv.");
                return "add_employee";
            }
        } catch (NumberFormatException e) {
            model.addAttribute("error", "Salariul trebuie sa fie un numar valid.");
            return "add_employee";
        }

        // Hash the password
        parola = PasswordUtil.generateSHA256(parola);

        // Convert optional fields (oras, strada, numar, telefon) from empty strings to null
        oras = oras != null && !oras.isEmpty() ? oras : null;
        strada = strada != null && !strada.isEmpty() ? strada : null;
        numar = numar != null && !numar.isEmpty() ? numar : null;
        telefon = telefon != null && !telefon.isEmpty() ? telefon : null;

        // Set default for isAdmin
        if (isAdmin == null) {
            isAdmin = false;
        }

        // Create and save Angajat
        Angajat angajat = new Angajat(nume, prenume, username, parola, isAdmin, cnpLong,
                Sex.fromString(sex.toUpperCase()), oras, strada, numar, telefon,
                LocalDate.parse(dataNasterii), salariuInt);
        angajatService.addAngajat(angajat);

        return "angajati";
    }


    @GetMapping("/delete_employee")
    public String showDeleteEmployeePage() {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }

        return "delete_employee";
    }

    @PostMapping("/eliminare-angajat")
    public String deleteEmployee(@RequestParam String username, Model model) {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }

        username = username != null ? username.trim() : null;

        // Check "username" is not empty
        if (username == null || username.isEmpty()) {
            model.addAttribute("error", "Numele nu poate fi gol.");
            return "delete_employee";
        }

        // Check if the username exists
        if (angajatService.findByUsername(username).isEmpty() || angajatService.findByUsername(username).get().isActiv() == false) {
            model.addAttribute("error", "Username-ul nu exista.");
            return "delete_employee";
        }

        // Delete the angajat (make inactive)
        model.addAttribute("username", username);
        return "delete_employee_confirm";
    }

    @PostMapping("/stergere_angajat_final")
    public String deleteEmployeeFinal(@RequestParam String username, Model model) {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }

        angajatService.deleteAngajatByUsername(username);
        return "angajati";
    }

    @GetMapping("/view-angajati")
    public String showViewAngajatiPage(Model model) {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }

        model.addAttribute("angajati", angajatService.getAllAngajati());
        return "view_angajati";
    }

    @GetMapping("/search-angajati")
    public String showSearchAngajatiPage() {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }

        return "search_angajati";
    }

    @GetMapping("/search_angajati")
    public String searchAngajati(
            @RequestParam(required = false) String nume,
            @RequestParam(required = false) String prenume,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String cnp,
            @RequestParam(required = false) String oras,
            @RequestParam(required = false) String sex,
            @RequestParam(required = false) String minSalariu,
            @RequestParam(required = false) String maxSalariu,
            @RequestParam(required = false) String isAdmin,
            @RequestParam(required = false) String isActiv,
            @RequestParam(required = false) String minDataNasterii,
            @RequestParam(required = false) String maxDataNasterii,
            @RequestParam(required = false) String minDataAngajarii,
            @RequestParam(required = false) String maxDataAngajarii,
            Model model) {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }

        // Normalize, trim, and validate the inputs
        nume = (nume != null && !nume.isEmpty()) ? nume.trim() : null;
        prenume = (prenume != null && !prenume.isEmpty()) ? prenume.trim() : null;
        username = (username != null && !username.isEmpty()) ? username.trim() : null;
        cnp = (cnp != null && !cnp.isEmpty()) ? cnp.trim() : null;
        oras = (oras != null && !oras.isEmpty()) ? oras.trim() : null;
        sex = (sex != null && !sex.isEmpty()) ? sex.trim() : null;
        minSalariu = (minSalariu != null && !minSalariu.isEmpty()) ? minSalariu.trim() : null;
        maxSalariu = (maxSalariu != null && !maxSalariu.isEmpty()) ? maxSalariu.trim() : null;
        minDataNasterii = (minDataNasterii != null && !minDataNasterii.isEmpty()) ? minDataNasterii.trim() : null;
        maxDataNasterii = (maxDataNasterii != null && !maxDataNasterii.isEmpty()) ? maxDataNasterii.trim() : null;
        minDataAngajarii = (minDataAngajarii != null && !minDataAngajarii.isEmpty()) ? minDataAngajarii.trim() : null;
        maxDataAngajarii = (maxDataAngajarii != null && !maxDataAngajarii.isEmpty()) ? maxDataAngajarii.trim() : null;

        // Convert "da/nu" to Boolean values (case insensitive) with validation
        Boolean admin = null;
        if (isAdmin != null && !isAdmin.isEmpty()) {
            if (isAdmin.equalsIgnoreCase("da")) {
                admin = true;
            } else if (isAdmin.equalsIgnoreCase("nu")) {
                admin = false;
            } else {
                model.addAttribute("error", "Valoarea pentru 'Admin' trebuie să fie 'da' sau 'nu'.");
                return "search_angajati";
            }
        }

        Boolean activ = null;
        if (isActiv != null && !isActiv.isEmpty()) {
            if (isActiv.equalsIgnoreCase("da")) {
                activ = true;
            } else if (isActiv.equalsIgnoreCase("nu")) {
                activ = false;
            } else {
                model.addAttribute("error", "Valoarea pentru 'Activ' trebuie să fie 'da' sau 'nu'.");
                return "search_angajati";
            }
        }

        // Validate CNP (must be numeric and exactly 13 digits)
        Long cnpLong = null;
        if (cnp != null) {
            if (!cnp.matches("\\d+")) {
                model.addAttribute("error", "CNP trebuie să conțină doar cifre.");
                return "search_angajati";
            } else if (cnp.length() != 13) {
                model.addAttribute("error", "CNP trebuie să aibă exact 13 cifre.");
                return "search_angajati";
            } else {
                cnpLong = Long.parseLong(cnp);
            }
        }

        // Validate salaries
        try {
            if (minSalariu != null) Integer.parseInt(minSalariu);
            if (maxSalariu != null) Integer.parseInt(maxSalariu);
        } catch (NumberFormatException e) {
            model.addAttribute("error", "Salariile trebuie să fie numere întregi.");
            return "search_angajati";
        }

//        check max salary is greater than min salary
        if (minSalariu != null && maxSalariu != null) {
            if (Integer.parseInt(minSalariu) > Integer.parseInt(maxSalariu)) {
                model.addAttribute("error", "Salariul maxim trebuie să fie mai mare decât salariul minim.");
                return "search_angajati";
            }
        }

        // Validate sex
        if (sex != null && !sex.matches("[mMfF]")) {
            model.addAttribute("error", "Sexul trebuie să fie 'M' sau 'F'.");
            return "search_angajati";
        }

        // Validate dates
        try {
            if (minDataNasterii != null) LocalDate.parse(minDataNasterii);
            if (maxDataNasterii != null) LocalDate.parse(maxDataNasterii);
            if (minDataAngajarii != null) LocalDate.parse(minDataAngajarii);
            if (maxDataAngajarii != null) LocalDate.parse(maxDataAngajarii);
        } catch (DateTimeParseException e) {
            model.addAttribute("error", "Data trebuie să fie în formatul 'yyyy-MM-dd'.");
            return "search_angajati";
        }

//        check max date is greater than min date
        if (minDataNasterii != null && maxDataNasterii != null) {
            if (LocalDate.parse(minDataNasterii).isAfter(LocalDate.parse(maxDataNasterii))) {
                model.addAttribute("error", "Data de naștere minimă trebuie să fie înainte de data de naștere maximă.");
                return "search_angajati";
            }
        }

        if (minDataAngajarii != null && maxDataAngajarii != null) {
            if (LocalDate.parse(minDataAngajarii).isAfter(LocalDate.parse(maxDataAngajarii))) {
                model.addAttribute("error", "Data de angajare minimă trebuie să fie înainte de data de angajare maximă.");
                return "search_angajati";
            }
        }

        // Search logic
        List<Angajat> angajati = angajatService.searchAngajati(
                nume, prenume, username, cnpLong, oras, sex,
                minSalariu != null ? Integer.parseInt(minSalariu) : null,
                maxSalariu != null ? Integer.parseInt(maxSalariu) : null,
                admin, activ,
                minDataNasterii != null ? LocalDate.parse(minDataNasterii) : null,
                maxDataNasterii != null ? LocalDate.parse(maxDataNasterii) : null,
                minDataAngajarii != null ? LocalDate.parse(minDataAngajarii) : null,
                maxDataAngajarii != null ? LocalDate.parse(maxDataAngajarii) : null);

        model.addAttribute("angajati", angajati);

        return "angajati_list";
    }

    @PostMapping("/schimbare-salariu")
    public String showChangeSalaryPage() {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }


        return "schimbare_salariu";
    }

    @PostMapping("/schimbare_salariu")
    public String changeSalary(@RequestParam String username,
                               @RequestParam String salariu,
                               Model model) {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }


        username = username != null ? username.trim() : null;
        salariu = salariu != null ? salariu.trim() : null;

        // Check "username" is not empty
        if (username == null || username.isEmpty()) {
            model.addAttribute("error", "Username-ul nu poate fi gol.");
            return "schimbare_salariu";
        }

        // Check if the username exists
        if (angajatService.findByUsername(username).isEmpty()) {
            model.addAttribute("error", "Username-ul nu exista.");
            return "schimbare_salariu";
        }

        // Check "salariu"
        if (salariu == null || salariu.isEmpty()) {
            model.addAttribute("error", "Salariul nu poate fi gol.");
            return "schimbare_salariu";
        }

        // Convert salariu to int
        int salariuInt = 0;
        try {
            salariuInt = Integer.parseInt(salariu); // Convert from String to int
            if (salariuInt < 0) {
                model.addAttribute("error", "Salariul trebuie sa fie pozitiv.");
                return "schimbare_salariu";
            }
        } catch (NumberFormatException e) {
            model.addAttribute("error", "Salariul trebuie sa fie un numar valid.");
            return "schimbare_salariu";
        }

        // Change the salary
        angajatService.changeSalaryByUsername(username, salariuInt);

        return "angajati";
    }

    @PostMapping("/schimbare-admin")
    public String showChangeAdminPage()
    {
        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }


        return "schimbare_admin";
    }

    @PostMapping("/schimbare_admin")
    public String changeAdmin(@RequestParam String username,
                              @RequestParam String admin,
                              Model model) {

        if (CurrentUser.isCurrentUserNull()) {
            return "redirect:/login";
        }

        if (!CurrentUser.getCurrentUser().isAdmin()) {
            return "redirect:/home";
        }


        username = username != null ? username.trim() : null;
        admin = admin != null ? admin.trim() : null;

        // Check "username" is not empty
        if (username == null || username.isEmpty()) {
            model.addAttribute("error", "Username-ul nu poate fi gol.");
            return "schimbare_admin";
        }

        // Check if the username exists
        if (angajatService.findByUsername(username).isEmpty()) {
            model.addAttribute("error", "Username nu exista.");
            return "schimbare_admin";
        }

        // Check "admin"
        if (admin == null || admin.isEmpty()) {
            model.addAttribute("error", "Campul admin trebuie sa fie completat.");
            return "schimbare_admin";
        }

        // Convert admin to boolean
        boolean isAdmin = false;
        if (admin.equalsIgnoreCase("da")) {
            isAdmin = true;
        } else if (admin.equalsIgnoreCase("nu")) {
            isAdmin = false;
        } else {
            model.addAttribute("error", "Admin accepta doar valorile 'da' sau 'nu'.");
            return "schimbare_admin";
        }

        // Change the admin status
        angajatService.changeAdminByUsername(username, isAdmin);
        if (Objects.equals(CurrentUser.getCurrentUser().getUsername(), username)) {
            if (!isAdmin) {
                currentUser = null;
                return "redirect:/login";
            } else {
                currentUser.setAdmin(true);

            }
        }

        return "angajati";

    }
}
