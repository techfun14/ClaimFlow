package com.ClaimFlow.ClaimCore.claims;

import com.ClaimFlow.ClaimCore.security.ClaimFlowUser;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/claims")
public class ClaimQueryController {
    private final JdbcTemplate jdbcTemplate;

    public ClaimQueryController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping
    public List<ClaimSummary> listClaims(@AuthenticationPrincipal ClaimFlowUser user) {
        return jdbcTemplate.query(
                """
                SELECT id, claim_number, member_name, insurer_name, claim_amount,
                       status, submitted_at, created_at
                FROM claim
                WHERE company_id = ?
                ORDER BY created_at DESC, id DESC
                """,
                (rs, rowNum) -> new ClaimSummary(
                        rs.getLong("id"), rs.getString("claim_number"),
                        rs.getString("member_name"), rs.getString("insurer_name"),
                        rs.getBigDecimal("claim_amount"), rs.getString("status"),
                        rs.getObject("submitted_at", LocalDateTime.class),
                        rs.getObject("created_at", LocalDateTime.class)
                ), user.companyId()
        );
    }

    public record ClaimSummary(Long id, String claimNumber, String memberName,
                               String insurerName, BigDecimal claimAmount, String status,
                               LocalDateTime submittedAt, LocalDateTime createdAt) {}
}
