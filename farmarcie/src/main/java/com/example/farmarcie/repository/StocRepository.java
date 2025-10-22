/** Clasa pentru Repository-ul Stocuri
 * @author Popa Mihai
 * @version 29 Decembrie 2024
 */

package com.example.farmarcie.repository;

import com.example.farmarcie.model.Stoc;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StocRepository {
    private final JdbcTemplate jdbcTemplate;

    public StocRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Stoc> getAllStocuri() {
        return jdbcTemplate.query(
                "SELECT S.id_stoc, S.id_MEDICAMENT, M.nume as nume_medicament," +
                        "S.id_distribuitor, D.nume as nume_distribuitor, S.cantitate, S.lot," +
                        " S.data_expirare FROM stocuri AS S JOIN medicamente AS M" +
                        " ON S.id_medicament = M.id_medicament JOIN distribuitori AS D" +
                        " ON S.id_distribuitor = D.id_distribuitor", (resultSet, i) -> new Stoc(
                        resultSet.getInt("id_stoc"),
                        resultSet.getInt("id_medicament"),
                        resultSet.getString("nume_medicament"),
                        resultSet.getInt("id_distribuitor"),
                        resultSet.getString("nume_distribuitor"),
                        resultSet.getInt("cantitate"),
                        resultSet.getDate("lot").toLocalDate(),
                        resultSet.getDate("data_expirare").toLocalDate()
                )
        );
    }

    public void removeOldStoc() {
        jdbcTemplate.update(
                "DELETE FROM stocuri WHERE data_expirare < CURRENT_DATE"
        );
    }

    public void removeEmptyStoc() {
        jdbcTemplate.update(
                "DELETE FROM stocuri WHERE cantitate = 0"
        );
    }

    public List<Stoc> cautareMedicamente(String nume, String substantaActiva, String forma, Integer doza) {

        String query = "SELECT sub.numeMedicament, sub.numeDistribuitor, sub.cantitate, sub.lot, sub.data_expirare " +
                "FROM (" +
                "    SELECT M.nume as numeMedicament, D.nume as numeDistribuitor, S.cantitate, " +
                "           S.lot, S.data_expirare " +
                "    FROM stocuri AS S " +
                "    JOIN medicamente AS M ON S.id_medicament = M.id_medicament " +
                "    JOIN distribuitori AS D ON S.id_distribuitor = D.id_distribuitor" +
                ") AS sub " +
                "WHERE 1 = 1";

        List<Object> params = new ArrayList<>();

        if (nume != null && !nume.isEmpty()) {
            query += " AND LOWER(sub.numeMedicament) = LOWER(?)";
            params.add(nume);
        }

        if (substantaActiva != null && !substantaActiva.isEmpty()) {
            query += " AND LOWER(sub.substanta_activa) = LOWER(?)";
            params.add(substantaActiva);
        }

        if (forma != null && !forma.isEmpty()) {
            query += " AND LOWER(sub.forma) = LOWER(?)";
            params.add(forma);
        }

        if (doza != null && doza > 0) {
            query += " AND sub.doza = ?";
            params.add(doza);
        }

        return jdbcTemplate.query(query, params.toArray(), (resultSet, i) -> new Stoc(
                resultSet.getString("numeMedicament"),
                resultSet.getString("numeDistribuitor"),
                resultSet.getInt("cantitate"),
                (resultSet.getDate("lot") != null ? resultSet.getDate("lot").toLocalDate() : null),
                resultSet.getDate("data_expirare") != null ? resultSet.getDate("data_expirare").toLocalDate() : null
        ));
    }


    public void addStock(int idMedicament, int idDistribuitor, int cantitate, LocalDate lot, LocalDate dataExpirare) {
        jdbcTemplate.update("INSERT INTO stocuri (id_medicament, id_distribuitor, cantitate, lot, data_expirare) VALUES (?, ?, ?, ?, ?)",
                idMedicament, idDistribuitor, cantitate, lot, dataExpirare);
    }

    public List<Stoc> getStocuriByMedicamentId(int idMedicament) {
        return jdbcTemplate.query(
                "SELECT S.id_stoc, S.id_MEDICAMENT, M.nume as nume_medicament," +
                        "S.id_distribuitor, D.nume as nume_distribuitor, S.cantitate, S.lot," +
                        " S.data_expirare FROM stocuri AS S JOIN medicamente AS M" +
                        " ON S.id_medicament = M.id_medicament JOIN distribuitori AS D" +
                        " ON S.id_distribuitor = D.id_distribuitor" +
                        " WHERE S.id_medicament = ? " +
                        "AND S.data_expirare > CURRENT_DATE " +
                        "ORDER BY S.data_expirare ASC", (resultSet, i) -> new Stoc(
                        resultSet.getInt("id_stoc"),
                        resultSet.getInt("id_medicament"),
                        resultSet.getString("nume_medicament"),
                        resultSet.getInt("id_distribuitor"),
                        resultSet.getString("nume_distribuitor"),
                        resultSet.getInt("cantitate"),
                        resultSet.getDate("lot").toLocalDate(),
                        resultSet.getDate("data_expirare").toLocalDate()
                ), idMedicament
        );
    }

    public void updateStoc(int idStoc, int cantitate) {
        jdbcTemplate.update("UPDATE stocuri SET cantitate = ? WHERE id_stoc = ?", cantitate, idStoc);
    }


}
