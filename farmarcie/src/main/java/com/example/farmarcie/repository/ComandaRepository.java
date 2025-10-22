/** Clsa pentru Repository-ul Comanda
 * @author Popa Mihai
 * @version 30 decembrie 2024
 */

package com.example.farmarcie.repository;

import com.example.farmarcie.model.Comanda;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ComandaRepository {
    private final JdbcTemplate jdbcTemplate;

    public ComandaRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Comanda> getComenzi() {
        return jdbcTemplate.query("SELECT C.id_comanda, C.cod_comanda, A.nume AS nume_angajat," +
                " A.prenume AS prenume_angajat, D.nume as nume_distribuitor,C.data_comanda," +
                        " C.cost  FROM comenzi AS C JOIN angajati as A ON C.id_angajat = A.id_angajat" +
                        " JOIN distribuitori AS D ON D.id_distribuitor = C.id_distribuitor ORDER BY C.id_comanda",
                (resultSet, i) -> new Comanda(
                        resultSet.getInt("id_comanda"),
                        resultSet.getString("cod_comanda"),
                        resultSet.getString("nume_angajat"),
                        resultSet.getString("prenume_angajat"),
                        resultSet.getString("nume_distribuitor"),
                        resultSet.getDate("data_comanda").toLocalDate(),
                        resultSet.getDouble("cost")
                ));
    }

    public boolean existsComanda(String cod) {
        return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM comenzi" +
                        " WHERE LOWER(cod_comanda) = LOWER(?)",
                new Object[]{cod},
                Integer.class) > 0;
    }

    public int getIdComanda(String codComanda) {
        return jdbcTemplate.queryForObject("SELECT id_comanda FROM comenzi" +
                        " WHERE LOWER(cod_comanda) = LOWER(?)",
                new Object[]{codComanda},
                Integer.class);
    }

    public void saveComanda(Comanda comanda) {
        jdbcTemplate.update("INSERT INTO comenzi (id_angajat, id_distribuitor, data_comanda, cost)" +
                        " VALUES (?, ?, ?, ?)",
                comanda.getIdAngajat(),
                comanda.getIdDistribuitor(),
                comanda.getDataComanda(),
                comanda.getCost());
    }

    public Integer getlastId() {
        return jdbcTemplate.queryForObject("SELECT MAX(id_comanda) FROM comenzi", Integer.class);
    }

    public void addCodComanda(String codComanda, int idComanda) {
        jdbcTemplate.update("UPDATE comenzi SET cod_comanda = ? WHERE id_comanda = ?",
                codComanda, idComanda);
    }
}
