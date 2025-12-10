package com.coopcredit.application.dto.member;

import com.coopcredit.domain.model.member.Member;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MemberDTO(
        String documento,
        String nombre,
        BigDecimal salario,
        LocalDate fechaAfiliacion,
        String estado
) {
    public static MemberDTO fromDomain(Member member) {
        return new MemberDTO(
                member.getDocumentId(),
                member.getFullName(),
                member.getSalary(),
                member.getMembershipDate(),
                member.getStatus().name()
        );
    }
}
