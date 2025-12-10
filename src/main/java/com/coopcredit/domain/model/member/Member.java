package com.coopcredit.domain.model.member;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

/**
 * Domain model for a cooperative member (affiliate).
 *
 * Design notes:
 * - Single Responsibility: this class only models Member state and simple behaviors (status, seniority).
 * - Validation is done at construction and in setters to keep the entity in a valid state.
 * - This is a POJO (no framework annotations). Persistence mapping will be handled by adapters.
 */
public class Member {
    private final String documentId;         // Unique document identifier (dni, cedula, etc.)
    private String fullName;
    private BigDecimal salary;               // Monthly salary (must be > 0)
    private LocalDate membershipDate;        // Date the member joined
    private MemberStatus status;             // ACTIVO / INACTIVO

    /**
     * Create a new Member.
     *
     * @param documentId     unique document id, not null/empty
     * @param fullName       full name, not null/empty
     * @param salary         monthly salary, must be > 0
     * @param membershipDate date of affiliation, not null
     * @param status         member status, not null
     */
    public Member(String documentId, String fullName, BigDecimal salary, LocalDate membershipDate, MemberStatus status) {
        validateDocumentId(documentId);
        validateFullName(fullName);
        validateSalary(salary);
        Objects.requireNonNull(membershipDate, "membershipDate must not be null");
        Objects.requireNonNull(status, "status must not be null");

        this.documentId = documentId;
        this.fullName = fullName;
        this.salary = salary;
        this.membershipDate = membershipDate;
        this.status = status;
    }

    // ------ Business / validation helpers ------

    private void validateDocumentId(String documentId) {
        if (documentId == null || documentId.trim().isEmpty()) {
            throw new IllegalArgumentException("documentId must not be null or empty");
        }
    }

    private void validateFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("fullName must not be null or empty");
        }
    }

    private void validateSalary(BigDecimal salary) {
        if (salary == null) {
            throw new IllegalArgumentException("salary must not be null");
        }
        if (salary.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("salary must be greater than zero");
        }
    }

    // ------ Public domain behaviors ------

    /**
     * Returns the membership seniority in full months between membershipDate and the given reference date.
     * Use this method to validate minimum seniority business rules.
     *
     * @param referenceDate date to compute seniority against (not null)
     * @return months of seniority (>= 0)
     */
    public int getSeniorityMonths(LocalDate referenceDate) {
        Objects.requireNonNull(referenceDate, "referenceDate must not be null");
        if (!referenceDate.isAfter(membershipDate)) {
            return 0;
        }
        Period p = Period.between(membershipDate, referenceDate);
        return p.getYears() * 12 + p.getMonths();
    }

    /**
     * Indicates whether the member is active (allowed to request loans).
     *
     * @return true if status == ACTIVO
     */
    public boolean isActive() {
        return this.status == MemberStatus.ACTIVO;
    }

    /**
     * Updates basic profile fields. This method enforces invariants (salary > 0).
     *
     * @param fullName new full name (must not be null/empty)
     * @param salary   new salary (must be > 0)
     */
    public void updateProfile(String fullName, BigDecimal salary) {
        validateFullName(fullName);
        validateSalary(salary);
        this.fullName = fullName;
        this.salary = salary;
    }

    /**
     * Activate the member.
     */
    public void activate() {
        this.status = MemberStatus.ACTIVO;
    }

    /**
     * Deactivate the member.
     */
    public void deactivate() {
        this.status = MemberStatus.INACTIVO;
    }

    // ------ Getters (no setters for documentId) ------

    public String getDocumentId() {
        return documentId;
    }

    public String getFullName() {
        return fullName;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public LocalDate getMembershipDate() {
        return membershipDate;
    }

    public MemberStatus getStatus() {
        return status;
    }

    // ------ equals / hashCode based on documentId (domain unique identity) ------

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Member member = (Member) o;
        return documentId.equals(member.documentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(documentId);
    }

    // ------ Domain enums ------

    public enum MemberStatus {
        ACTIVO,
        INACTIVO
    }
}
