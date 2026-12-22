package com.ClaimFlow.ClaimCore.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

@Service
public class ClaimRegistrationService {

    public String registerClaim(
            String memberName,
            LocalDate admissionDate,
            LocalDate coverStartDate,
            LocalDate coverEndDate) {

        if (admissionDate == null || coverStartDate == null || coverEndDate == null) {
            throw new IllegalArgumentException("Date fields cannot be null");
        }

        if (coverStartDate.isAfter(coverEndDate)) {
            throw new IllegalArgumentException("Invalid cover period");
        }

        if (admissionDate.isBefore(coverStartDate)
                || admissionDate.isAfter(coverEndDate)) {
            throw new IllegalArgumentException(
                    "Claim registration refused: Member cover is not in force on admission date");
        }

        return "Claim registered successfully for " + memberName;
    }
}