/** Clasa pentru Repository-ul DetaliiBonRepository
 * @author Popa Mihai
 * @version 30 decembrie 2024
 */


package com.example.farmarcie.repository;

import com.example.farmarcie.model.DetaliiBon;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DetaliiBonRepository {

    private final JdbcTemplate jdbcTemplate;

    public DetaliiBonRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<DetaliiBon> getBon(String cod) {
        return jdbcTemplate.query("SELECT B.cod_bon, M.nume AS numeMedicament, P.nume AS numeProducator, D.cantitate, D.pret_unitar" +
                " FROM detalii_bonURI AS D" +
                " JOIN bonuri AS B ON D.id_bon = B.id_bon" +
                " JOIN medicamente AS M ON D.id_medicament = M.id_medicament" +
                " JOIN producatori AS P ON M.id_producator = P.id_producator" +
                " WHERE LOWER(B.cod_bon) = LOWER(?)", new Object[]{cod}, (resultSet, i) ->
                new DetaliiBon(
                        resultSet.getString("cod_bon"),
                        resultSet.getString("numeMedicament"),
                        resultSet.getInt("cantitate"),
                        resultSet.getDouble("pret_unitar")
                ));
    }

    public void saveDetaliiBon(DetaliiBon detaliiBon) {
        jdbcTemplate.update("INSERT INTO detalii_bonuri (id_bon, id_medicament, cantitate, pret_unitar) VALUES (?, ?, ?, ?)",
                detaliiBon.getIdBon(),
                detaliiBon.getIdMedicament(),
                detaliiBon.getCantitate(),
                detaliiBon.getPretUnitar());
    }

}
