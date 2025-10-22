/** Clasa pentru Repository-ul Statistici
 * @author Popa Mihai
 * @version 9 Ianuarie 2024
 */

package com.example.farmarcie.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class StatisticiRepository {
    private final JdbcTemplate jdbcTemplate;

    public StatisticiRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Float getMoneyMadeToday() {
        Float result = jdbcTemplate.queryForObject("SELECT SUM(valoare) FROM bonuri WHERE data_bon = Date('now')",
                Float.class);
        return result != null ? result : 0f;
    }

    public Float getMoneyMadeThisMonth() {
        Float result = jdbcTemplate.queryForObject("SELECT SUM(valoare)" +
                " FROM bonuri WHERE DATE_TRUNC('month', data_bon) " +
                "= DATE_TRUNC('month', CURRENT_DATE);", Float.class);
        return result != null ? result : 0f;
    }

    public Float getMoneyMadeThisYear() {
        Float result = jdbcTemplate.queryForObject("SELECT SUM(valoare)" +
                " FROM bonuri WHERE DATE_TRUNC('year', data_bon) " +
                "= DATE_TRUNC('year', CURRENT_DATE);", Float.class);
        return result != null ? result : 0f;
    }

    public Float getMoneySpentToday() {
        Float result = jdbcTemplate.queryForObject("SELECT SUM(cost) FROM comenzi WHERE data_comanda = Date('now')",
                Float.class);
        return result != null ? result : 0f;
    }

    public Float getMoneySpentThisMonth() {
        Float result = jdbcTemplate.queryForObject("SELECT" +
                        " (SELECT SUM(angajati.salariu) FROM angajati WHERE angajati.is_activ = TRUE)" +
                        " + (SELECT SUM(comenzi.cost) FROM comenzi" +
                        " WHERE DATE_TRUNC('month', data_comanda) = DATE_TRUNC('month', CURRENT_DATE)) AS total_cheltuieli;",
                Float.class);
        return result != null ? result : 0f;
    }

    public Float getMoneySpentThisYear() {
        Float result = jdbcTemplate.queryForObject("SELECT " +
                        "(SELECT SUM(angajati.salariu) * EXTRACT(MONTH FROM CURRENT_DATE)" +
                        "  FROM angajati WHERE angajati.is_activ = TRUE)" +
                        " + (SELECT SUM(comenzi.cost) FROM comenzi" +
                        " WHERE DATE_TRUNC('year', data_comanda) = DATE_TRUNC('year', CURRENT_DATE))" +
                        " AS total_cheltuieli;",
                Float.class);
        return result != null ? result : 0f;
    }

    public List<Map<String, Float>> getBestPerformingProducers() {
        String sql = "SELECT p.nume, CAST(SUM(db.cantitate * db.pret_unitar) AS FLOAT) AS incasari " +
                "FROM producatori AS p " +
                "JOIN medicamente AS m ON p.id_producator = m.id_producator " +
                "JOIN detalii_bonuri AS db ON m.id_medicament = db.id_medicament " +
                "JOIN bonuri as b ON db.id_bon = b.id_bon " +
                "WHERE DATE_TRUNC('year', b.data_bon) = DATE_TRUNC('year', CURRENT_DATE) " +
                "GROUP BY p.id_producator, p.nume " +
                "HAVING SUM(db.cantitate * db.pret_unitar) > (" +
                "    SELECT AVG(db2.cantitate * db2.pret_unitar) " +
                "    FROM detalii_bonuri AS db2 " +
                "    JOIN bonuri AS b2 ON db2.id_bon = b2.id_bon " +
                "    WHERE DATE_TRUNC('year', b2.data_bon) = DATE_TRUNC('year', CURRENT_DATE)" +
                ") " +
                "ORDER BY incasari DESC";

        List<Map<String, Object>> results = jdbcTemplate.queryForList(sql);

        List<Map<String, Float>> convertedResults = new ArrayList<>();
        for (Map<String, Object> row : results) {
            Map<String, Float> convertedRow = new HashMap<>();
            convertedRow.put(row.get("nume").toString(),  ((Double) row.get("incasari")).floatValue());
            convertedResults.add(convertedRow);
        }

        return convertedResults;
    }

    public List<Map<String, Object>> getMedicamentStatisticsForCurrentYear() {
        String sql = """
                SELECT m.nume, 
                       SUM(db.cantitate) AS cantitate_vanduta, 
                       SUM(db.cantitate * db.pret_unitar) AS valoare_totala
                FROM medicamente AS m
                JOIN (SELECT db.* 
                      FROM detalii_bonuri AS db
                      JOIN bonuri AS b ON db.id_bon = b.id_bon
                      WHERE DATE_TRUNC('year', b.data_bon) = DATE_TRUNC('year', CURRENT_DATE)) AS db
                ON m.id_medicament = db.id_medicament
                WHERE m.is_disponibil = TRUE
                GROUP BY m.nume, m.id_medicament
                ORDER BY m.id_medicament;
                """;

        return jdbcTemplate.queryForList(sql);
    }

    public List<Map<String, Object>> getClientSpendingDetails() {
        String sql = """
                SELECT
                    c.cod_client, c.nume || ' ' || c.prenume as nume,
                    SUM(db.cantitate * db.pret_unitar) AS total_cheltuit_fara_discount,
                    (SELECT SUM(b1.valoare)
                     FROM bonuri AS b1
                     WHERE b1.id_client = c.id_client) AS total_cheltuit_cu_discount,
                    SUM(db.cantitate * db.pret_unitar) -
                    (SELECT SUM(b1.valoare)
                     FROM bonuri AS b1
                     WHERE b1.id_client = c.id_client) AS discount
                FROM clienti AS c
                         JOIN bonuri AS b ON c.id_client = b.id_client
                         JOIN detalii_bonuri AS db ON b.id_bon = db.id_bon
                WHERE b.id_client IS NOT NULL
                GROUP BY c.id_client, c.nume, c.cod_client, c.prenume
                ORDER BY c.id_client
                """;

        return jdbcTemplate.queryForList(sql);
    }

    public List<Map<String, Object>> getAngajatiCommandDetails() {
        String sql = """
                SELECT
                    concat(a.nume, ' ', a.prenume) AS nume,
                    COUNT(c.id_comanda) AS numar_comenzi,
                    SUM(c.cost) AS valoare_totala
                FROM angajati AS a
                         JOIN comenzi AS c ON a.id_angajat = c.id_angajat
                WHERE c.data_comanda IN (
                    SELECT c1.data_comanda
                    FROM comenzi AS c1
                    WHERE DATE_TRUNC('YEAR', c1.data_comanda) = DATE_TRUNC('YEAR', CURRENT_DATE)
                )
                AND a.is_activ = TRUE
                GROUP BY a.id_angajat, a.nume, a.prenume
                """;

        return jdbcTemplate.queryForList(sql);
    }

    public List<Map<String, Object>> getAngajatiVanzariDetails() {
        String sql = """
                SELECT
                    sub.nume,
                    sub.numar_vanzari,
                    sub.valoare_totala
                FROM (
                    SELECT
                        concat(a.nume, ' ', a.prenume) AS nume,
                        COUNT(b.id_bon) AS numar_vanzari,
                        SUM(b.valoare) AS valoare_totala 
                    FROM angajati AS a
                    JOIN bonuri AS b ON a.id_angajat = b.id_angajat
                    WHERE DATE_TRUNC('YEAR', b.data_bon) = DATE_TRUNC('YEAR', CURRENT_DATE) 
                    AND a.is_activ = TRUE
                    GROUP BY a.id_angajat, a.nume, a.prenume
                ) AS sub
                ORDER BY sub.valoare_totala DESC
                """;

        return jdbcTemplate.queryForList(sql);
    }

}
