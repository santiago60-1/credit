package com.coopcredit.infrastructure.persistence.jpa.member;

import com.coopcredit.domain.model.member.Member;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class MemberMapper {

    // De dominio a entidad
    public MemberEntity toEntity(Member member) {
        if (member == null) return null;

        MemberEntity entity = new MemberEntity();
        entity.setId(member.getDocumentId() != null ? member.getDocumentId().toString() : null);
        entity.setDocumento(member.getDocumentId());
        entity.setNombre(member.getFullName());
        entity.setSalario(member.getSalary().doubleValue());
        entity.setFechaAfiliacion(member.getMembershipDate());
        entity.setEstado(member.getStatus() != null ? member.getStatus().name() : Member.MemberStatus.INACTIVO.name());
        return entity;
    }

    // De entidad a dominio
    public Member toDomain(MemberEntity entity) {
        if (entity == null) return null;

        return new Member(
                entity.getDocumento(),
                entity.getNombre(),
                BigDecimal.valueOf(entity.getSalario()),
                entity.getFechaAfiliacion(),
                entity.getEstado() != null ? Member.MemberStatus.valueOf(entity.getEstado()) : Member.MemberStatus.INACTIVO
        );
    }
}
