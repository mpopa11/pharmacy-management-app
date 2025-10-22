/** Clasa pentru Repository-ul Client
 * @author Popa Mihai
 * @version 27 Decembrie 2024
 */

package com.example.farmarcie.repository;

import com.example.farmarcie.model.Client;
import org.springframework.dao.DataAccessException;
import org.springframework.data.relational.core.sql.In;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ClientRepository {
    private final JdbcTemplate jdbcTemplate;

    public ClientRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Client> getAllClienti() {
        return jdbcTemplate.query(
                "SELECT id_client, cod_client, nume, prenume, telefon, email, total_cheltuit, discount FROM clienti",
                (resultSet, i) -> new Client(
                        resultSet.getInt("id_client"), // Correct column name
                        resultSet.getString("cod_client"), // Correct column name
                        resultSet.getString("nume"),
                        resultSet.getString("prenume"),
                        resultSet.getString("telefon"),
                        resultSet.getString("email"),
                        resultSet.getDouble("total_cheltuit"), // Correct column name
                        resultSet.getFloat("discount")
                )
        );
    }

    public void deleteClient(String codClient) {
        jdbcTemplate.update("DELETE FROM clienti WHERE LOWER(cod_client) = LOWER(?)", codClient);
    }

    public boolean checkClientIdExists(String codClient) {
        try {
            String sql = "SELECT EXISTS (SELECT 1 FROM clienti WHERE LOWER(cod_client) = LOWER(?))";
            return jdbcTemplate.queryForObject(sql, new Object[]{codClient}, Boolean.class);
        } catch (DataAccessException e) {
            // Log the exception and handle it properly (optional)
            // logger.error("Error checking if client ID exists: ", e);
            return false; // Return false in case of an error (or rethrow the exception as per your handling strategy)
        }
    }

    public void addClient(Client client) {
        jdbcTemplate.update(
                "INSERT INTO clienti (cod_client, nume, prenume, telefon, email) VALUES (?, ?, ?, ?, ?)",
                client.getCodClient(),
                client.getNume(),
                client.getPrenume(),
                client.getTelefon(),
                client.getEmail()
        );
    }

    public Integer getMaxClientId() {
        return jdbcTemplate.queryForObject("SELECT MAX(id_client) FROM clienti", Integer.class);
    }

    public boolean checkMailExists(String mail) {
        try {
            String sql = "SELECT EXISTS (SELECT 1 FROM clienti WHERE LOWER(email) = LOWER(?))";
            return jdbcTemplate.queryForObject(sql, new Object[]{mail}, Boolean.class);
        } catch (DataAccessException e) {
            // Log the exception and handle it properly (optional)
            // logger.error("Error checking if mail exists: ", e);
            return false; // Return false in case of an error (or rethrow the exception as per your handling strategy)
        }
    }

    public Integer getId(String nume) {
        try {
            return jdbcTemplate.queryForObject(
                    "SELECT id_client FROM clienti" +
                            " WHERE LOWER(cod_client) = LOWER(?)",
                    new Object[]{nume},
                    Integer.class
            );
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            // Return -1 if no result is found
            return -1;
        }
    }

    public float getDiscount(String codClient) {
        return jdbcTemplate.queryForObject(
                "SELECT discount FROM clienti WHERE LOWER(cod_client) = LOWER(?)",
                new Object[]{codClient},
                Float.class
        );
    }

    public Double getTotalSpent(Integer clientId) {
        return jdbcTemplate.queryForObject(
                "SELECT total_cheltuit FROM clienti WHERE id_client = ?",
                new Object[]{clientId},
                Double.class
        );
    }

    public void updateDiscountAndTotalSpent(Integer clientId, float discount, Double totalSpent) {
        jdbcTemplate.update(
                "UPDATE clienti SET discount = ?, total_cheltuit = ? WHERE id_client = ?",
                discount, totalSpent, clientId
        );
    }


}

