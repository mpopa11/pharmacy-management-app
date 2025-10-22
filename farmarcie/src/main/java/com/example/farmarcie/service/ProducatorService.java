/** Clasa pentru Service-ul Producator
 * @author Popa Mihai
 *  @version 29 decembrie 2024
 */

package com.example.farmarcie.service;

import com.example.farmarcie.model.Producator;
import com.example.farmarcie.repository.ProducatorRepository;
import com.example.farmarcie.utils.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.example.farmarcie.utils.StringUtils.trimIfNotNull;

@Service
public class ProducatorService {

    private final ProducatorRepository producatorRepository;

    public ProducatorService(ProducatorRepository producatorRepository) {
        this.producatorRepository = producatorRepository;
    }

    public List<Producator> getAllProducatori() {
        return producatorRepository.getAllProducatori();
    }

    public String addProducator(String nume, String telefon, String email,
                                String tara, String oras, String strada, String numar) {

        nume = StringUtils.trimIfNotNull(nume);
        telefon = StringUtils.trimIfNotNull(telefon);
        email = StringUtils.trimIfNotNull(email);
        tara = StringUtils.trimIfNotNull(tara);
        oras = StringUtils.trimIfNotNull(oras);
        strada = StringUtils.trimIfNotNull(strada);
        numar = StringUtils.trimIfNotNull(numar);

        if (StringUtils.isEmpty(nume)) return "Numele producatorului nu poate fi gol";

        // Check if the producer already exists
        if (producatorRepository.getId(nume) != -1) return "Producatorul exista deja";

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

        producatorRepository.addProducator(nume, telefon, email, tara, oras, strada, numarInt);
        return null;
    }


}
