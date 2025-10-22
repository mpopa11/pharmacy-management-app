/** Clasa pentru Repository-ul Angajat
 * @author Popa Mihai
 * @version 27 Decembrie 2024
 */

package com.example.farmarcie.repository;

import com.example.farmarcie.model.Angajat;
import com.example.farmarcie.utils.Sex;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.swing.plaf.synth.SynthTextAreaUI;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.time.LocalDate;

@Repository
public class AngajatRepository {
    private final JdbcTemplate jdbcTemplate;

    public AngajatRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private Angajat mapResultSetToAngajat(ResultSet resultSet) throws SQLException {
        Angajat angajat = new Angajat();
        angajat.setAngajatId(resultSet.getInt("id_angajat"));
        angajat.setNume(resultSet.getString("nume"));
        angajat.setPrenume(resultSet.getString("prenume"));
        angajat.setUsername(resultSet.getString("username"));
        angajat.setParola(resultSet.getString("parola"));
        angajat.setAdmin(resultSet.getBoolean("is_admin"));
        angajat.setActiv(resultSet.getBoolean("is_activ"));
        angajat.setCnp(resultSet.getLong("cnp"));

        // Map the `sex` column to the `Sex` enum with error handling
        String sexFromDb = resultSet.getString("sex");
        if (sexFromDb != null) {
            try {
                angajat.setSex(Sex.valueOf(sexFromDb.toUpperCase()));
            } catch (IllegalArgumentException e) {
                // Handle invalid
            }
        }

        angajat.setOras(resultSet.getString("oras"));
        angajat.setStrada(resultSet.getString("strada"));
        angajat.setNumar(resultSet.getString("numar"));
        angajat.setTelefon(resultSet.getString("telefon"));

        // Handle nullable dates
        angajat.setDataNasterii(
                resultSet.getDate("data_nasterii") != null ?
                        resultSet.getDate("data_nasterii").toLocalDate() : null
        );
        angajat.setDataAngajarii(
                resultSet.getDate("data_angajarii") != null ?
                        resultSet.getDate("data_angajarii").toLocalDate() : null
        );

        angajat.setSalariu(resultSet.getInt("salariu"));

        return angajat;
    }

    public Optional<Angajat> findByUsername(String username) {
        String sql = "SELECT * FROM angajati WHERE username = ?";
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(sql,
                    (rs, rowNum) -> mapResultSetToAngajat(rs), username));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public Optional<Angajat> findByCnp(long cnp) {
        String sql = "SELECT * FROM angajati WHERE cnp = ?";
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(sql,
                    (rs, rowNum) -> mapResultSetToAngajat(rs), cnp));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public void addAngajat(Angajat angajat) {
        String sql = "INSERT INTO angajati (nume, prenume, username, parola," +
                " is_admin, is_activ, cnp, sex, oras, strada, numar, telefon," +
                " data_nasterii, data_angajarii, salariu) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        jdbcTemplate.update(sql,
                angajat.getNume(),
                angajat.getPrenume(),
                angajat.getUsername(),
                angajat.getParola(),
                angajat.isAdmin(),
                angajat.isActiv(),
                angajat.getCnp(),
                angajat.getSex().toString(),
                angajat.getOras(),
                angajat.getStrada(),
                angajat.getNumar(),
                angajat.getTelefon(),
                angajat.getDataNasterii(),
                angajat.getDataAngajarii(),
                angajat.getSalariu());
    }

    public void deleteAngajatByUsername(String username) {
        String sql = "UPDATE angajati SET is_activ = FALSE WHERE username = ?";
        jdbcTemplate.update(sql, username);
    }

    public List<Angajat> getAllAngajati() {
        String sql = "SELECT * FROM angajati WHERE is_activ = TRUE ORDER BY ID_ANGAJAT ASC";
        return jdbcTemplate.query(sql, (rs, rowNum) -> mapResultSetToAngajat(rs));
    }

    public List<Angajat> searchAngajati(String nume, String prenume, String username, Long cnp,
                                        String oras, String sex, Integer minSalariu, Integer maxSalariu,
                                        Boolean isAdmin, Boolean isActiv, LocalDate minDataNasterii,
                                        LocalDate maxDataNasterii, LocalDate minDataAngajarii,
                                        LocalDate maxDataAngajarii) {

        // Start with the base query which is always true (1=1) so that all records are returned if no filters are provided.
        StringBuilder sql = new StringBuilder("SELECT * FROM angajati WHERE 1 = 1");

        // List to hold query parameters
        List<Object> params = new ArrayList<>();

        // Add conditions dynamically only if the corresponding parameter is not null
        if (nume != null) {
            sql.append(" AND nume = ?");
            params.add(nume);
        }
        if (prenume != null) {
            sql.append(" AND prenume = ?");
            params.add(prenume);
        }
        if (username != null) {
            sql.append(" AND username = ?");
            params.add(username);
        }
        if (cnp != null) {
            sql.append(" AND cnp = ?");
            params.add(cnp);
        }
        if (oras != null) {
            sql.append(" AND oras = ?");
            params.add(oras);
        }
        if (sex != null) {
            sql.append(" AND sex = ?");
            params.add(sex);
        }
        if (minSalariu != null) {
            sql.append(" AND salariu >= ?");
            params.add(minSalariu);
        }
        if (maxSalariu != null) {
            sql.append(" AND salariu <= ?");
            params.add(maxSalariu);
        }
        if (minDataNasterii != null) {
            sql.append(" AND data_nasterii >= ?");
            params.add(minDataNasterii);
        }
        if (maxDataNasterii != null) {
            sql.append(" AND data_nasterii <= ?");
            params.add(maxDataNasterii);
        }
        if (minDataAngajarii != null) {
            sql.append(" AND data_angajarii >= ?");
            params.add(minDataAngajarii);
        }
        if (maxDataAngajarii != null) {
            sql.append(" AND data_angajarii <= ?");
            params.add(maxDataAngajarii);
        }
        if (isAdmin != null) {
            sql.append(" AND is_admin = ?");
            System.out.println(isAdmin);
            params.add(isAdmin);
        }
        if (isActiv != null) {
            sql.append(" AND is_activ = ?");
            System.out.println(isActiv);
            params.add(isActiv);
        }

        sql.append(" ORDER BY ID_ANGAJAT ASC");
        // Execute the query with the constructed SQL and parameters
        return jdbcTemplate.query(sql.toString(), params.toArray(), (rs, rowNum) -> mapResultSetToAngajat(rs));
    }

    public void changeSalary(String username, Integer newSalary) {
        String sql = "UPDATE angajati SET salariu = ? WHERE username = ?";
        jdbcTemplate.update(sql, newSalary, username);
    }

    public void changeAdmin(String username, Boolean newAdmin) {
        String sql = "UPDATE angajati SET is_admin = ? WHERE username = ?";
        jdbcTemplate.update(sql, newAdmin, username);
    }
}
