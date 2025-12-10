package com.coopcredit.infrastructure.persistence.jpa.loan;

import com.coopcredit.domain.model.loan.LoanRequest;
import com.coopcredit.domain.model.member.Member;
import com.coopcredit.domain.model.risk.RiskEvaluation;
import com.coopcredit.infrastructure.persistence.jpa.member.MemberEntity;
import com.coopcredit.infrastructure.persistence.jpa.member.MemberRepositoryJpa;
import com.coopcredit.infrastructure.persistence.jpa.risk.RiskEvaluationEntity;
import com.coopcredit.infrastructure.persistence.jpa.risk.RiskEvaluationRepositoryJpa;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Component
public class LoanMapper {

    private final MemberRepositoryJpa memberRepositoryJpa;
    private final RiskEvaluationRepositoryJpa riskRepositoryJpa;

    public LoanMapper(MemberRepositoryJpa memberRepositoryJpa, RiskEvaluationRepositoryJpa riskRepositoryJpa) {
        this.memberRepositoryJpa = memberRepositoryJpa;
        this.riskRepositoryJpa = riskRepositoryJpa;
    }

    public LoanRequestEntity toEntity(LoanRequest domain) {
        if (domain == null) return null;

        LoanRequestEntity entity = new LoanRequestEntity();
        entity.setId(domain.getId() != null ? domain.getId().toString() : null);
        entity.setMonto(domain.getLoanAmount());
        entity.setPlazo(domain.getTermMonths());
        entity.setTasa(domain.getAnnualInterestRate().doubleValue());
        entity.setFechaSolicitud(domain.getCreatedAt().toLocalDate());
        entity.setEstado(domain.getStatus());
        return entity;
    }

    public LoanRequest toDomain(LoanRequestEntity entity) {
        if (entity == null) return null;

        Member member = null;
        if (entity.getMember() != null) {
            MemberEntity memberEntity = entity.getMember();
            member = new Member(
                    memberEntity.getDocumento(),
                    memberEntity.getNombre(),
                    BigDecimal.valueOf(memberEntity.getSalario()),
                    memberEntity.getFechaAfiliacion(),
                    Member.MemberStatus.valueOf(memberEntity.getEstado())
            );
        }

        RiskEvaluation evaluation = null;
        if (entity.getEvaluacion() != null) {
            RiskEvaluationEntity riskEntity = entity.getEvaluacion();
            evaluation = new RiskEvaluation(
                    riskEntity.getId(),                 // id
                    riskEntity.getScore(),              // score
                    riskEntity.getNivelRiesgo(),       // RiskLevel
                    riskEntity.getDetalle(),           // detalle
                    OffsetDateTime.now()               // evaluatedAt
            );
        }

        LoanRequest request = new LoanRequest(
                entity.getId() != null ? Long.parseLong(entity.getId()) : null,
                member,
                entity.getMonto(),
                entity.getPlazo(),
                BigDecimal.valueOf(entity.getTasa()),
                entity.getFechaSolicitud().atStartOfDay()
        );

        if (entity.getEstado() != null) {
            request.updateStatus(entity.getEstado());
        }

        if (evaluation != null) {
            request.attachEvaluation(evaluation);
        }

        return request;
    }

    public LoanRequestEntity toEntity(LoanRequest domain, MemberEntity memberEntity, RiskEvaluationEntity evaluationEntity) {
        if (domain == null) return null;

        LoanRequestEntity entity = new LoanRequestEntity();
        entity.setId(domain.getId() != null ? domain.getId().toString() : null);
        entity.setMember(memberEntity);
        entity.setMonto(domain.getLoanAmount());
        entity.setPlazo(domain.getTermMonths());
        entity.setTasa(domain.getAnnualInterestRate().doubleValue());
        entity.setFechaSolicitud(domain.getCreatedAt().toLocalDate());
        entity.setEstado(domain.getStatus());
        entity.setEvaluacion(evaluationEntity);
        return entity;
    }

    public LoanRequest toDomain(LoanRequestEntity entity, Member member, RiskEvaluation evaluation) {
        if (entity == null) return null;

        LoanRequest request = new LoanRequest(
                entity.getId() != null ? Long.parseLong(entity.getId()) : null,
                member,
                entity.getMonto(),
                entity.getPlazo(),
                BigDecimal.valueOf(entity.getTasa()),
                entity.getFechaSolicitud().atStartOfDay()
        );

        if (entity.getEstado() != null) {
            request.updateStatus(entity.getEstado());
        }

        if (evaluation != null) {
            request.attachEvaluation(evaluation);
        }

        return request;
    }
}
