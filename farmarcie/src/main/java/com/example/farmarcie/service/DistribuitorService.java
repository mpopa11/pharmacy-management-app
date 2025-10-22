/** Clasa pentru Service-ul distribuitor
 * @author Popa Mihai
 *  @version 29 decembrie 2024
 */

package com.example.farmarcie.service;

import com.example.farmarcie.model.Distribuitor;
import com.example.farmarcie.repository.DistribuitorRepository;
import org.springframework.stereotype.Service;

import com.example.farmarcie.utils.StringUtils;

import java.util.List;

@Service
public class DistribuitorService {
    private final DistribuitorRepository distribuitorRepository;

    public DistribuitorService(DistribuitorRepository distribuitorRepository) {
        this.distribuitorRepository = distribuitorRepository;
    }

    public List<Distribuitor> getAllDistribuitori() {
        return distribuitorRepository.getAllDistribuitori();
    }

    public int getId(String nume) {
        return distribuitorRepository.getId(nume);
    }

    public String addDistribuitor(String nume, String telefon, String email, String oras, String strada, String numar) {

        nume = StringUtils.trimIfNotNull(nume);
        telefon = StringUtils.trimIfNotNull(telefon);
        email = StringUtils.trimIfNotNull(email);
        oras = StringUtils.trimIfNotNull(oras);
        strada = StringUtils.trimIfNotNull(strada);
        numar = StringUtils.trimIfNotNull(numar);

        if (StringUtils.isEmpty(nume)) return "Numele distribuitorului nu poate fi gol";

        // Check if the producer already exists
        if (distribuitorRepository.getId(nume) != -1) return "Distribuitorul exista deja";

        // Validate phone number if provided
        if (!StringUtils.isEmpty(telefon) && !telefon.matches("0[0-9]{9}")) {
            return "Numarul de telefon nu este valid";
        }

        // Validate email if provided
        if (!StringUtils.isEmpty(email) &&
                !email.matches("^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$")) {
            return "Adresa de email nu este valida";
        }

        // Parse and validate numar if provided
        Integer numarInt = null;
        if (!StringUtils.isEmpty(numar)) {
            try {
                numarInt = Integer.parseInt(numar);
                if (numarInt <= 0) return "Numarul trebuie sa fie un numar pozitiv";
            } catch (NumberFormatException e) {
                return "Numarul trebuie sa fie un numar intreg";
            }
        }

        distribuitorRepository.addDistribuitor(nume, telefon, email, oras, strada, numarInt);
        return null;
    }
}
