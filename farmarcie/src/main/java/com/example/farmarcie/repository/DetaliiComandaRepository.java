/** Clasa pentru Repository-ul DetaliiComanda
 * @author Popa Mihai
 * @version 30 decembrie 2024
 */

package com.example.farmarcie.repository;

import com.example.farmarcie.model.DetaliiComanda;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DetaliiComandaRepository {

    private final JdbcTemplate jdbcTemplate;

    public DetaliiComandaRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<DetaliiComanda> getDetaliiComanda(int idComanda) {
        return jdbcTemplate.query("SELECT M.nume AS numeMedicament, P.nume as numeProducator, D.cantitate, D.pret_unitar " +
                        "FROM detalii_comenzi AS D " +
                        "JOIN medicamente AS M ON M.id_medicament = D.id_medicament " +
                        "JOIN producatori AS P ON D.id_producator = P.id_producator WHERE D.id_comanda = ?",
                new Object[]{idComanda},
                (resultSet, i) -> new DetaliiComanda(
                        resultSet.getString("numeMedicament"),
                        resultSet.getString("numeProducator"),
                        resultSet.getInt("cantitate"),
                        resultSet.getDouble("pret_unitar")
                ));
    }

    public void saveOrder(DetaliiComanda detaliiComanda) {
        jdbcTemplate.update("INSERT INTO detalii_comenzi (id_comanda, id_medicament, id_producator, cantitate, pret_unitar) VALUES (?, ?, ?, ?, ?)",
                detaliiComanda.getIdComanda(),
                detaliiComanda.getIdMedicament(),
                detaliiComanda.getIdProducator(),
                detaliiComanda.getCantitate(),
                detaliiComanda.getPretUnitar());
    }
}
