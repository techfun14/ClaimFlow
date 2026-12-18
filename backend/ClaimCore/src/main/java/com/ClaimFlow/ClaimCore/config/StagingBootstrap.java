package com.ClaimFlow.ClaimCore.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

@Configuration
public class StagingBootstrap {
    @Bean
    ApplicationRunner bootstrapStagingAccount(
            JdbcTemplate jdbc,
            PasswordEncoder passwordEncoder,
            PlatformTransactionManager transactionManager,
            @Value("${claimflow.bootstrap.enabled:false}") boolean enabled,
            @Value("${claimflow.bootstrap.company-name:}") String companyName,
            @Value("${claimflow.bootstrap.company-code:}") String companyCode,
            @Value("${claimflow.bootstrap.branch-name:}") String branchName,
            @Value("${claimflow.bootstrap.branch-code:}") String branchCode,
            @Value("${claimflow.bootstrap.user-name:}") String userName,
            @Value("${claimflow.bootstrap.email:}") String email,
            @Value("${claimflow.bootstrap.password:}") String password
    ) {
        return args -> {
            if (!enabled) return;
            if (companyName.isBlank() || companyCode.isBlank() || branchName.isBlank()
                    || branchCode.isBlank() || userName.isBlank() || email.isBlank() || password.length() < 12) {
                throw new IllegalStateException("Staging bootstrap requires company, branch and user details; password must be at least 12 characters.");
            }
            TransactionTemplate transaction = new TransactionTemplate(transactionManager);
            transaction.executeWithoutResult(status -> createInitialAccount(jdbc, passwordEncoder,
                    companyName, companyCode, branchName, branchCode, userName, email, password));
        };
    }

    public void createInitialAccount(JdbcTemplate jdbc, PasswordEncoder encoder,
                                     String companyName, String companyCode,
                                     String branchName, String branchCode,
                                     String userName, String email, String password) {
        Long companyId = jdbc.queryForObject(
                "INSERT INTO organisation(name, code, active) VALUES (?, ?, TRUE) " +
                        "ON CONFLICT (code) DO UPDATE SET name = EXCLUDED.name RETURNING id",
                Long.class, companyName, companyCode);
        Long roleId = jdbc.queryForObject(
                "INSERT INTO app_role(company_id, name, code, description) VALUES (?, 'Administrator', 'ADMIN', 'Initial staging administrator') " +
                        "ON CONFLICT (company_id, code) DO UPDATE SET name = EXCLUDED.name RETURNING id",
                Long.class, companyId);
        Long branchId = jdbc.queryForObject(
                "INSERT INTO branch(company_id, name, code, active) VALUES (?, ?, ?, TRUE) " +
                        "ON CONFLICT (company_id, code) DO UPDATE SET name = EXCLUDED.name RETURNING id",
                Long.class, companyId, branchName, branchCode);
        jdbc.update(
                "INSERT INTO app_user(company_id, branch_id, role_id, full_name, email, password_hash, active) " +
                        "VALUES (?, ?, ?, ?, ?, ?, TRUE) " +
                        "ON CONFLICT (company_id, email) DO UPDATE SET branch_id = EXCLUDED.branch_id, " +
                        "role_id = EXCLUDED.role_id, full_name = EXCLUDED.full_name, " +
                        "password_hash = EXCLUDED.password_hash, active = TRUE",
                companyId, branchId, roleId, userName, email, encoder.encode(password));
    }
}
