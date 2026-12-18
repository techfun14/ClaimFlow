package com.ClaimFlow.ClaimCore.security;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ClaimFlowUserDetailsService implements UserDetailsService {
    private final JdbcTemplate jdbcTemplate;

    public ClaimFlowUserDetailsService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        String[] parts = username.split("\\|", 2);
        if (parts.length != 2 || parts[0].isBlank() || parts[1].isBlank()) {
            throw new UsernameNotFoundException("Use COMPANY_CODE|email as the login username");
        }

        ClaimFlowUser user = jdbcTemplate.query(
                """
                SELECT u.id, u.company_id, u.branch_id, o.code AS company_code,
                       u.email, u.full_name, u.password_hash, u.active, r.code AS role_code
                FROM app_user u
                JOIN organisation o ON o.id = u.company_id
                JOIN app_role r ON r.id = u.role_id AND r.company_id = u.company_id
                JOIN branch b ON b.id = u.branch_id AND b.company_id = u.company_id
                WHERE LOWER(o.code) = LOWER(?) AND LOWER(u.email) = LOWER(?)
                  AND o.active = TRUE AND b.active = TRUE
                """,
                rs -> {
                    if (!rs.next()) return null;
                    return new ClaimFlowUser(
                            rs.getLong("id"), rs.getLong("company_id"), rs.getLong("branch_id"),
                            rs.getString("company_code"), rs.getString("email"),
                            rs.getString("full_name"), rs.getString("password_hash"),
                            rs.getBoolean("active"), rs.getString("role_code")
                    );
                }, parts[0].trim(), parts[1].trim()
        );
        if (user == null) {
            throw new UsernameNotFoundException("Invalid company code or email");
        }
        return user;
    }
}
