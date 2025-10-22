/** Clasa pentru Service-ul Comanda
 * @author Popa Mihai
 * @version 30 decembrie 2024
 */

package com.example.farmarcie.service;

import com.example.farmarcie.model.Comanda;
import com.example.farmarcie.model.DetaliiComanda;
import com.example.farmarcie.repository.ComandaRepository;
import com.example.farmarcie.repository.DetaliiComandaRepository;
import com.example.farmarcie.repository.MedicamentRepository;
import com.example.farmarcie.repository.StocRepository;
import com.example.farmarcie.utils.CurrentUser;
import com.example.farmarcie.utils.ValidationResult;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Service
public class ComandaService {

    private final ComandaRepository comandaRepository;
    private final DetaliiComandaRepository detaliiComandaRepository;
    private final MedicamentRepository medicamentRepository;
    private final StocRepository stocRepository;

    public ComandaService(ComandaRepository comandaRepository, DetaliiComandaRepository detaliiComandaRepository,
                          MedicamentRepository medicamentRepository, StocRepository stocRepository) {
        this.comandaRepository = comandaRepository;
        this.detaliiComandaRepository = detaliiComandaRepository;
        this.medicamentRepository = medicamentRepository;
        this.stocRepository = stocRepository;
    }

    public List<Comanda> getComenzi() {
        return comandaRepository.getComenzi();
    }

    public String existsComanda(String cod) {
        if (comandaRepository.existsComanda(cod)) {
            return null;
        } else {
            return "Comanda cu codul " + cod + " nu exista!";
        }
    }

    public List<DetaliiComanda> getComanda(String codComanda) {
        int idComanda = comandaRepository.getIdComanda(codComanda);
        return detaliiComandaRepository.getDetaliiComanda(idComanda);
    }

    public ValidationResult validateMedicamentAndQuantity(String numeMedicament, String cantitate, List<String> numeMedicamente) {
        ValidationResult result = new ValidationResult();

        // Check if numeMedicament is null or empty
        if (numeMedicament == null || numeMedicament.isBlank()) {
            result.setValid(false);
            result.setErrorMessage("Numele medicamentului nu poate fi gol!");
            return result;
        }

        // Check if cantitate is null or empty
        if (cantitate == null || cantitate.isBlank()) {
            result.setValid(false);
            result.setErrorMessage("Cantitatea nu poate fi goala!");
            return result;
        }

        // Check if cantitate is a valid number
        try {
            int cantitateInt = Integer.parseInt(cantitate);
            if (cantitateInt <= 0) {
                result.setValid(false);
                result.setErrorMessage("Cantitatea trebuie să fie un număr pozitiv.");
                return result;
            }
        } catch (NumberFormatException e) {
            result.setValid(false);
            result.setErrorMessage("Cantitatea trebuie să fie un număr valid.");
            return result;
        }

        // Check if the medicament exists in the database
        if (!medicamentRepository.exists(numeMedicament)) {
            result.setValid(false);
            result.setErrorMessage("Medicamentul cu numele " + numeMedicament + " nu exista!");
            return result;
        }

        // Check if the medicament is already in the order
        if (numeMedicamente.contains(numeMedicament)) {
            result.setValid(false);
            result.setErrorMessage("Medicamentul cu numele " + numeMedicament + " este deja in comanda");
            return result;
        }

        // If all checks passed
        result.setValid(true);
        return result;
    }

    // Method to finalize the order
    public String finalizeazaComanda(int idDistribuitor, List<String> numeMedicamente, List<Integer> cantitati) {
        // Check if numeMedicamente is empty
        if (numeMedicamente == null || numeMedicamente.isEmpty()) {
            return "Nu există medicamente în comandă.";
        }
//        get medicamente ids
        List<Integer> idMedicamente = new ArrayList<>();
        for (String numeMedicament : numeMedicamente) {
            idMedicamente.add(medicamentRepository.getMedicamentIdByName(numeMedicament));
        }
//        get producatori ids
        List<Integer> idProducatori = new ArrayList<>();
        for (int idMedicament : idMedicamente) {
            idProducatori.add(medicamentRepository.getProducatorIdByMedicamentId(idMedicament));
        }

//        get preturi
        List<Double> preturi = new ArrayList<>();
        for (int idMedicament : idMedicamente) {
            preturi.add(medicamentRepository.getPretByMedicamentId(idMedicament) / 2);
        }

//        get id of the current user
        int idUser = CurrentUser.getCurrentUser().getIdAngajat();
//        get current date
        LocalDate date = LocalDate.now();
//        get total cost
        double cost = 0;
        for (double pret : preturi) {
            cost += pret * cantitati.get(preturi.indexOf(pret));
        }

        Comanda comanda = new Comanda(idUser, idDistribuitor, date, cost);

//      add comanda to comenzi table
        comandaRepository.saveComanda(comanda);

//        get id of the last comanda
        int idComanda = comandaRepository.getlastId();

//        add cod comanda
        String codComanda = "CMD" + idComanda;

        comandaRepository.addCodComanda(codComanda, idComanda);


        List<DetaliiComanda> order = new ArrayList<>();
        for (int i = 0; i < numeMedicamente.size(); i++) {
            order.add(new DetaliiComanda(idComanda,idMedicamente.get(i), idProducatori.get(i), cantitati.get(i), preturi.get(i)));
        }

        for (DetaliiComanda detaliiComanda : order) {
            detaliiComandaRepository.saveOrder(detaliiComanda);
        }

//        create the stocks in stocuri database
        for (int idMedicament : idMedicamente) {
            stocRepository.addStock(idMedicament, idDistribuitor, cantitati.get(
                    idMedicamente.indexOf(idMedicament)), date, date.plusYears(1));
        }

        return null;
    }
}


