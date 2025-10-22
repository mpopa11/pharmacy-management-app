/** Clasa pentru Repository-ul de Medicament
 * @author Popa Mihai
 * @version 28 Decembrie 2024
 */

package com.example.farmarcie.repository;

import com.example.farmarcie.model.Medicament;
import com.example.farmarcie.model.Stoc;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MedicamentRepository {

    private final JdbcTemplate jdbcTemplate;

    public MedicamentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Medicament> getAllMedicamente() {
        return jdbcTemplate.query(
                "SELECT M.id_medicament, M.nume, M.substanta_activa, M.forma," +
                        " M.doza, M.pret, M.id_producator, P.nume AS nume_producator, M.is_disponibil " +
                        "FROM medicamente AS M JOIN producatori AS P ON M.id_producator = P.id_producator",
                (resultSet, i) -> new Medicament(
                        resultSet.getInt("id_medicament"),
                        resultSet.getString("nume"),
                        resultSet.getString("substanta_activa"),
                        resultSet.getString("forma"),
                        resultSet.getInt("doza"),
                        resultSet.getDouble("pret"),
                        resultSet.getInt("id_producator"),
                        resultSet.getString("nume_producator"),
                        resultSet.getBoolean("is_disponibil")
                ));
    }

    public Integer getMedicamentIdByName(String nume) {
        return jdbcTemplate.queryForObject(
                "SELECT id_medicament FROM medicamente WHERE LOWER(nume) = LOWER(?)",
                new Object[]{nume},
                Integer.class
        );
    }

    public Integer getProducatorIdByMedicamentId(Integer idMedicament) {
        return jdbcTemplate.queryForObject(
                "SELECT id_producator FROM medicamente WHERE id_medicament = ?",
                new Object[]{idMedicament},
                Integer.class
        );
    }

    public Double getPretByMedicamentId(Integer idMedicament) {
        return jdbcTemplate.queryForObject(
                "SELECT pret FROM medicamente WHERE id_medicament = ?",
                new Object[]{idMedicament},
                Double.class
        );
    }

    public void addMedicament(Medicament medicament) {
        jdbcTemplate.update(
                "INSERT INTO medicamente(nume, substanta_activa, forma, doza, pret, id_producator, is_disponibil) VALUES (?, ?, ?, ?, ?, ?, TRUE)",
                medicament.getNume(), medicament.getSubstantaActiva(), medicament.getForma(),
                medicament.getDoza(), medicament.getPret(), medicament.getIdProducator()
        );
    }


//    check if all good in query later
    public boolean exists(String nume) {
        return jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM medicamente WHERE LOWER(nume) = LOWER(?) AND is_disponibil = TRUE",
                new Object[]{nume},
                Integer.class
        ) > 0;
    }

    public void changePrice(String nume, Double pret) {
        jdbcTemplate.update(
                "UPDATE medicamente SET pret = ? WHERE LOWER(nume) = LOWER(?)",
                pret, nume
        );
    }

    public void eliminateMedicament(String nume) {
        jdbcTemplate.update(
                "UPDATE medicamente SET is_disponibil" +
                        " = FALSE WHERE LOWER(nume) = LOWER(?)",
                nume
        );
    }

    public Integer getCantitate(String nume) {
        return jdbcTemplate.queryForObject(
                "SELECT Sum(cantitate) FROM stocuri WHERE id_medicament" +
                        " = (SELECT id_medicament FROM medicamente WHERE LOWER(nume) = LOWER(?) AND data_expirare > CURRENT_DATE AND is_disponibil = TRUE)",
                new Object[]{nume},
                Integer.class
        );
    }

}
