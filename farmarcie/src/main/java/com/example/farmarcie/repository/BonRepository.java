/** Clasa pentru Repository-ul Bon
 * @author Popa Mihai
 * @version 30 decembrie 2024
 */

package com.example.farmarcie.repository;

import com.example.farmarcie.model.Bon;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BonRepository {

    private final JdbcTemplate jdbcTemplate;

    public BonRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Bon> getVanzari() {
        return jdbcTemplate.query("SELECT B.cod_bon, A.nume AS numeAngajat," +
                " A.prenume AS prenumeANGAJAT, C.cod_client, B.data_bon," +
                " B.valoare FROM bonuri as B" +
                " JOIN angajati AS A ON B.id_angajat = A.id_angajat" +
                " LEFT JOIN clienti AS C ON C.id_client = B.id_client ORDER BY B.id_bon",  (resultSet, i) ->
                new Bon(
                        resultSet.getString("cod_bon"),
                        resultSet.getString("numeAngajat"),
                        resultSet.getString("prenumeAngajat"),
                        resultSet.getString("cod_client"),
                        resultSet.getDate("data_bon").toLocalDate(),
                        resultSet.getDouble("valoare")

        ));
    }

    public boolean existsBon(String cod) {
        return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM bonuri" +
                        " WHERE LOWER(cod_bon) = LOWER(?)",
                new Object[]{cod},
                Integer.class) > 0;
    }

    public void saveBon(Bon bon) {
        jdbcTemplate.update("INSERT INTO bonuri ( id_angajat, id_client, data_bon, valoare) VALUES (?, ?, ?, ?)",
                bon.getAngajatId(),
                bon.getClientId(),
                bon.getDataBon(),
                bon.getValoare());
    }

    public Integer getlastId() {
        return jdbcTemplate.queryForObject("SELECT MAX(id_bon) FROM bonuri", Integer.class);
    }

    public void addCodBon(String cod, Integer idBon) {
        jdbcTemplate.update("UPDATE bonuri SET cod_bon = ? WHERE id_bon = ?", cod, idBon);
    }


}
