/** Clasa pentru Service-ul de Medicament
 * @author Popa Mihai
 * @version 29 Decembrie 2024
 */

package com.example.farmarcie.service;

import com.example.farmarcie.model.Medicament;
import com.example.farmarcie.model.Stoc;
import com.example.farmarcie.repository.MedicamentRepository;
import com.example.farmarcie.repository.ProducatorRepository;
import com.example.farmarcie.repository.StocRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.example.farmarcie.utils.StringUtils.*;

@Service
public class MedicamentService {
    private final MedicamentRepository medicamentRepository;
    private final ProducatorRepository producatorRepository;
    private final StocRepository stocRepository;

    public MedicamentService(MedicamentRepository medicamentRepository,
                             ProducatorRepository producatorRepository, StocRepository stocRepository) {
        this.medicamentRepository = medicamentRepository;
        this.producatorRepository = producatorRepository;
        this.stocRepository = stocRepository;
    }

    public List<Medicament> getMedicamente() {
        return medicamentRepository.getAllMedicamente();
    }

    public List<Stoc> getStocuri() {
        return stocRepository.getAllStocuri();
    }

    public boolean existsMedicament(String nume) {
        return medicamentRepository.exists(nume);
    }

    public String validateAndAddMedicament(String nume, String substantaActiva, String forma,
                                           String doza, String pret, String producator) {
        nume = trimIfNotNull(nume);
        substantaActiva = trimIfNotNull(substantaActiva);
        forma = trimIfNotNull(forma);
        doza = trimIfNotNull(doza);
        pret = trimIfNotNull(pret);
        producator = trimIfNotNull(producator);

        if (isEmpty(nume)) return "Numele medicamentului nu poate fi gol";
        if (medicamentRepository.exists(nume)) return "Medicamentul cu numele " + nume + " exista deja";
        if (isEmpty(substantaActiva)) return "Substanta activa nu poate fi goala";
        if (isEmpty(forma)) return "Forma medicamentului nu poate fi goala";
        if (!isPositiveInteger(doza)) return "Doza medicamentului trebuie sa fie un numar pozitiv";
        if (!isPositiveDouble(pret)) return "Pretul medicamentului trebuie sa fie un numar pozitiv";
        if (isEmpty(producator)) return "Producatorul medicamentului nu poate fi gol";

        int id_producator = producatorRepository.getId(producator);
        if (id_producator == -1) {
            return "Producatorul nu exista";
        }

        Medicament medicament = new Medicament(nume, substantaActiva, forma, Integer.parseInt(doza), Double.parseDouble(pret), id_producator);
        medicamentRepository.addMedicament(medicament);
        return null;
    }

    public List<Stoc> validateAndCautareMedicamente(String nume, String substantaActiva,
                                                    String forma, int doza) {

        nume = isEmpty(nume) ? null : trimIfNotNull(nume);
        substantaActiva = isEmpty(substantaActiva) ? null : trimIfNotNull(substantaActiva);
        forma = isEmpty(forma) ? null : trimIfNotNull(forma);

        return stocRepository.cautareMedicamente(nume, substantaActiva, forma, doza);
    }


    public String validateAndChangePrice(String nume, String pret) {
        nume = trimIfNotNull(nume);
        pret = trimIfNotNull(pret);

        if (isEmpty(nume)) return "Numele medicamentului nu poate fi gol";
        if (!medicamentRepository.exists(nume)) return "Medicamentul cu numele " + nume + " nu exista";
        if (!isPositiveDouble(pret)) return "Pretul medicamentului trebuie sa fie un numar pozitiv";

        medicamentRepository.changePrice(nume, Double.parseDouble(pret));
        return null;
    }

    public String validateAndPrepareEliminareMedicament(String nume) {
        nume = trimIfNotNull(nume);
        if (isEmpty(nume)) return "Numele medicamentului nu poate fi gol";
        if (!medicamentRepository.exists(nume)) return "Medicamentul cu numele " + nume + " nu exista";
        return null;
    }

    public void eliminateMedicament(String nume) {
        medicamentRepository.eliminateMedicament(nume);
    }

    public void removeStoc() {
        stocRepository.removeOldStoc();
        stocRepository.removeEmptyStoc();
    }


}
