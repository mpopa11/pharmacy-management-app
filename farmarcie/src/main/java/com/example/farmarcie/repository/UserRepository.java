/** Clasa pentru Repository-ul User
 * @author Popa Mihai
 * @version 10 Decembrie 2024
 */

package com.example.farmarcie.repository;

import com.example.farmarcie.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public class UserRepository {
    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<User> findByUsername(String username) {
        String sql = "SELECT * FROM angajati WHERE username = ?";

        return jdbcTemplate.query(sql, ps -> ps.setString(1, username), resultSet -> {
            if (resultSet.next()) {
                User user = new User();
                user.setIdAngajat(resultSet.getInt("id_angajat"));
                user.setUsername(resultSet.getString("username"));
                user.setPassword(resultSet.getString("parola"));
                user.setAdmin(resultSet.getBoolean("is_admin"));
                user.setActiv(resultSet.getBoolean("is_activ"));

                return Optional.of(user);
            } else {
                return Optional.empty();
            }
        });
    }


}
