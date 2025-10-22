/** Clasa pentru Repository-ul de Distribuitor
 * @author Popa Mihai
 * @version 29 Decembrie 2024
 */

package com.example.farmarcie.repository;

import com.example.farmarcie.model.Distribuitor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DistribuitorRepository {

    private final JdbcTemplate jdbcTemplate;

    public DistribuitorRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Distribuitor> getAllDistribuitori() {
        return jdbcTemplate.query("SELECT * FROM distribuitori ORDER BY id_distribuitor ASC", (resultSet, i) -> {
            return new Distribuitor(
                    resultSet.getInt("id_distribuitor"),
                    resultSet.getString("nume"),
                    resultSet.getString("telefon"),
                    resultSet.getString("email"),
                    resultSet.getString("oras"),
                    resultSet.getString("strada"),
                    // Use getObject to handle nullable Integer
                    resultSet.getObject("numar", Integer.class) // This will return null if the column is NULL
            );
        });
    }

    public int getId(String nume) {
        try {
            return jdbcTemplate.queryForObject("SELECT id_distribuitor FROM distribuitori WHERE LOWER(nume) = LOWER(?)",
                    new Object[]{nume}, Integer.class);
        } catch (EmptyResultDataAccessException e) {
            return -1; // Return -1 if the distributor doesn't exist
        }
    }

    public void addDistribuitor(String nume, String telefon, String email, String oras,
                              String strada, Integer numar) {
        String sql = "INSERT INTO distribuitori (nume, telefon, email, oras, strada, numar) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        // Pass null if numar is not valid
        jdbcTemplate.update(sql, nume, telefon, email, oras, strada, numar != null ? numar : null);
    }
}
