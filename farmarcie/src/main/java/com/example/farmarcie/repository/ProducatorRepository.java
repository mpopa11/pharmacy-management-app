/** Clasa pentru Repository-ul de Producator
 * @author Popa Mihai
 * @version 29 Decembrie 2024
 */


package com.example.farmarcie.repository;

import com.example.farmarcie.model.Producator;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProducatorRepository {

    private final JdbcTemplate jdbcTemplate;

    public ProducatorRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int getId(String nume) {
        try {
            return jdbcTemplate.queryForObject("SELECT id_producator FROM producatori WHERE LOWER(nume) = LOWER(?)",
                    new Object[]{nume}, Integer.class);
        } catch (EmptyResultDataAccessException e) {
            return -1; // Return -1 if the producer doesn't exist
        }
    }

    public List<Producator> getAllProducatori() {
        return jdbcTemplate.query("SELECT * FROM producatori ORDER BY id_producator ASC", (resultSet, i) -> {
            return new Producator(
                    resultSet.getInt("id_producator"),
                    resultSet.getString("nume"),
                    resultSet.getString("telefon"),
                    resultSet.getString("email"),
                    resultSet.getString("tara"),
                    resultSet.getString("oras"),
                    resultSet.getString("strada"),
                    // Use getObject to handle nullable Integer
                    resultSet.getObject("numar", Integer.class) // This will return null if the column is NULL
            );
        });
    }


    public void addProducator(String nume, String telefon, String email, String tara,
                              String oras, String strada, Integer numar) {
        String sql = "INSERT INTO producatori (nume, telefon, email, tara, oras, strada, numar) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?) ";
        // Pass null if numar is not valid
        jdbcTemplate.update(sql, nume, telefon, email, tara, oras, strada, numar != null ? numar : null);
    }


}
