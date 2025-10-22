/** Clasa pentru Service-ul Vanzare
 * @author Popa Mihai
 * @version 30 decembrie 2024
 */

package com.example.farmarcie.service;

import com.example.farmarcie.model.Bon;
import com.example.farmarcie.model.DetaliiBon;
import com.example.farmarcie.model.Stoc;
import com.example.farmarcie.repository.*;
import com.example.farmarcie.utils.CurrentUser;
import com.example.farmarcie.utils.ValidationResult;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static com.example.farmarcie.utils.StringUtils.trimIfNotNull;

@Service
public class VanzareService {
    private final BonRepository bonRepository;
    private final DetaliiBonRepository detaliiBonRepository;
    private final MedicamentRepository medicamentRepository;
    private final ClientService clientService;
    private final StocRepository stocRepository;
    private final ClientRepository clientRepository;

    public VanzareService(BonRepository bonRepository,
                          DetaliiBonRepository detaliiBonRepository,
                          MedicamentRepository medicamentRepository,
                          ClientService clientService, StocRepository stocRepository, ClientRepository clientRepository) {
        this.bonRepository = bonRepository;
        this.detaliiBonRepository = detaliiBonRepository;
        this.medicamentRepository = medicamentRepository;
        this.clientService = clientService;
        this.stocRepository = stocRepository;
        this.clientRepository = clientRepository;
    }

    public List<Bon> getVanzari() {
        return bonRepository.getVanzari();
    }

    public String existsBon(String cod) {
        if (bonRepository.existsBon(cod)) {
            return null;
        } else {
            return "Bonul cu codul " + cod + " nu exista!";
        }
    }

    public List<DetaliiBon> getBon(String cod) {
        return detaliiBonRepository.getBon(cod);
    }

    public ValidationResult validateMedicamentAndQuantity(String numeMedicament,
                                                          String cantitate,
                                                          List<String> numeMedicamente) {
        ValidationResult result = new ValidationResult();

        numeMedicament = trimIfNotNull(numeMedicament);
        cantitate = trimIfNotNull(cantitate);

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

//        check if there are enough medicaments in stock
        int cantitateInt = Integer.parseInt(cantitate);
        Integer cantitateInStoc = medicamentRepository.getCantitate(numeMedicament);

        if (cantitateInStoc == null) {
            result.setValid(false);
            result.setErrorMessage("Nu exista medicamentul " + numeMedicament + " in stoc.");
            return result;
        }

        if (cantitateInStoc < cantitateInt) {
            result.setValid(false);
            result.setErrorMessage("Nu sunt suficiente medicamente in stoc pentru "
                    + numeMedicament + ". In stoc sunt " + cantitateInStoc
                    + " medicamente. Va rugam reintroduceti.");
            return result;
        }

        // If all checks passed
        result.setValid(true);
        return result;
    }

    public String finalizeazaVanzare(String codClient,
                                     List<String> numeMedicamente,
                                     List<Integer> cantitati) {
        // Check if numeMedicamente is empty
        if (numeMedicamente == null || numeMedicamente.isEmpty()) {
            return "Nu există medicamente în comandă.";
        }

//        get medicamente ids
        List<Integer> idMedicamente = new ArrayList<>();
        for (String numeMedicament : numeMedicamente) {
            idMedicamente.add(medicamentRepository.getMedicamentIdByName(numeMedicament));
        }

//        get preturi
        List<Double> preturi = new ArrayList<>();
        for (int idMedicament : idMedicamente) {
            preturi.add(medicamentRepository.getPretByMedicamentId(idMedicament));
        }

//        create bon
        Integer idAngajat = CurrentUser.getCurrentUser().getIdAngajat();
        LocalDate date = LocalDate.now();
        Double valoare = 0.0;
        for (double pret : preturi) {
            valoare += pret * cantitati.get(preturi.indexOf(pret));
        }
        Integer clientId = clientService.getId(codClient) == -1 ? null : clientService.getId(codClient);

        if (clientId != null) {
            float discount = clientService.getDiscount(codClient);
            if (discount > 0) {
                valoare = valoare - valoare * discount / 100;
            }
        }

        Bon bon = new Bon(idAngajat, clientId, date, valoare);
        System.out.println(bon);

        bonRepository.saveBon(bon);

        Integer idBon = bonRepository.getlastId();

        String codBon = "BON" +  idBon;

        System.out.println(codBon);

        bonRepository.addCodBon(codBon, idBon);

        List<DetaliiBon> order = new ArrayList<>();
        for (int i = 0; i < numeMedicamente.size(); i++) {
            order.add(new DetaliiBon(idBon, idMedicamente.get(i), cantitati.get(i), preturi.get(i)));
        }

        for (DetaliiBon detaliiBon : order) {
            detaliiBonRepository.saveDetaliiBon(detaliiBon);
            System.out.println(detaliiBon);
        }

//        update stocuri
        for (int medId : idMedicamente) {
            List<Stoc> stocuri = stocRepository.getStocuriByMedicamentId(medId);
            Integer cantitateMedicamente = cantitati.get(idMedicamente.indexOf(medId));
            while (cantitateMedicamente > 0) {
                for (Stoc stoc : stocuri) {
                    if (stoc.getCantitate() > 0) {
                        int cantitate = Math.min(cantitateMedicamente, stoc.getCantitate());
                        stocRepository.updateStoc(stoc.getIdStoc(), stoc.getCantitate() - cantitate);
                        System.out.println(stoc.getCantitate() - cantitate);
                        cantitateMedicamente -= cantitate;
                    }
                }
            }
        }

//        if client is not null, update the discount and total spent
        if (clientId != null) {
            Double totalSpent = clientRepository.getTotalSpent(clientId);
            totalSpent += valoare;
//            give discount
            float discount = 0.0f;
            if (totalSpent >= 100 && totalSpent < 200) {
                discount = 2.5f;
            } else if (totalSpent >= 200 && totalSpent < 1000) {
                discount = 5.0f;
            } else if (totalSpent >= 1000) {
                discount = 7.5f;
            }
            clientRepository.updateDiscountAndTotalSpent(clientId, discount, totalSpent);
        }

        return null;
    }
}
