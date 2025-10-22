/** Clasa pentru Service-ul Angajat
 * @author Popa Mihai
 * @version 10 Decembrie 2024
 */

package com.example.farmarcie.service;

import com.example.farmarcie.model.Angajat;
import com.example.farmarcie.repository.AngajatRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AngajatService {

    private final AngajatRepository angajatRepository;

    public AngajatService(AngajatRepository angajatRepository) {
        this.angajatRepository = angajatRepository;
    }

    public void addAngajat(Angajat angajat) {
        angajatRepository.addAngajat(angajat);
    }

    public Optional<Angajat> findByUsername(String username) {
        return angajatRepository.findByUsername(username);
    }

    public Optional<Angajat> findByCnp(long cnp) {
        return angajatRepository.findByCnp(cnp);
    }

    public void deleteAngajatByUsername(String username) {
        angajatRepository.deleteAngajatByUsername(username);
    }

    public List<Angajat> getAllAngajati() {
        return angajatRepository.getAllAngajati();
    }

    public List<Angajat> searchAngajati(String nume, String prenume, String username, Long cnp,
                                        String oras, String sex, Integer minSalariu, Integer maxSalariu,
                                        Boolean isAdmin, Boolean isActiv, LocalDate minDataNasterii,
                                        LocalDate maxDataNasterii, LocalDate minDataAngajarii,
                                        LocalDate maxDataAngajarii) {
        return angajatRepository.searchAngajati(nume, prenume, username, cnp, oras, sex, minSalariu, maxSalariu,
                isAdmin, isActiv, minDataNasterii, maxDataNasterii,
                minDataAngajarii, maxDataAngajarii);
    }

    public void changeSalaryByUsername(String username, Integer newSalary) {
        angajatRepository.changeSalary(username, newSalary);
    }

    public void changeAdminByUsername(String username, Boolean newAdmin) {
        angajatRepository.changeAdmin(username, newAdmin);
    }
}