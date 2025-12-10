package com.coopcredit.domain.service.member;

import com.coopcredit.domain.model.member.Member;

import java.math.BigDecimal;
import java.time.LocalDate;

public class MemberDomainService {

    private static final int MINIMUM_ANTIGUITY_MONTHS = 6;

    /**
     * Validates the core business rules for creating a Member.
     */
    public void validateNewMember(Member member) {
        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null.");
        }

        if (member.getSalary().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Salary must be greater than 0.");
        }

        if (member.getDocumentId() == null || member.getDocumentId().isBlank()) {
            throw new IllegalArgumentException("Document cannot be empty.");
        }

        if (member.getMembershipDate().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Affiliation date cannot be in the future.");
        }
    }

    /**
     * Validates if a member is eligible to request a loan.
     */
    public void validateEligibilityForLoan(Member member) {
        if (!member.isActive()) {
            throw new IllegalStateException("Only ACTIVE members can request a loan.");
        }

        int months = member.getSeniorityMonths(LocalDate.now());
        if (months < MINIMUM_ANTIGUITY_MONTHS) {
            throw new IllegalStateException("Member must have at least " + MINIMUM_ANTIGUITY_MONTHS + " months of affiliation.");
        }
    }
}
