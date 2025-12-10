package com.coopcredit.application.service.member;

import com.coopcredit.application.dto.member.MemberDTO;
import com.coopcredit.domain.model.member.Member;
import com.coopcredit.infrastructure.persistence.jpa.member.MemberEntity;
import com.coopcredit.infrastructure.persistence.jpa.member.MemberRepositoryJpa;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class MemberService {

    private final MemberRepositoryJpa memberRepositoryJpa;

    public MemberService(MemberRepositoryJpa memberRepositoryJpa) {
        this.memberRepositoryJpa = memberRepositoryJpa;
    }

    // Crear nuevo miembro
    public Member createMember(MemberDTO dto) {
        // Validaciones
        if (memberRepositoryJpa.existsById(dto.documento())) {
            throw new IllegalArgumentException("Documento ya registrado");
        }

        if (dto.salario().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Salario debe ser mayor a 0");
        }

        MemberEntity entity = new MemberEntity();
        entity.setDocumento(dto.documento());
        entity.setNombre(dto.nombre());
        entity.setSalario(dto.salario().doubleValue());
        entity.setFechaAfiliacion(dto.fechaAfiliacion());
        entity.setEstado(dto.estado());

        MemberEntity saved = memberRepositoryJpa.save(entity);
        return mapToDomain(saved);
    }

    // Listar todos los miembros
    public List<Member> getAllMembers() {
        return memberRepositoryJpa.findAll()
                .stream()
                .map(this::mapToDomain)
                .collect(Collectors.toList());
    }

    // Obtener miembro por documento
    public Member getMemberByDocumento(String documento) {
        return memberRepositoryJpa.findById(documento)
                .map(this::mapToDomain)
                .orElseThrow(() -> new IllegalArgumentException("Miembro no encontrado"));
    }

    // Actualizar miembro
    public Member updateMember(String documento, MemberDTO dto) {
        MemberEntity entity = memberRepositoryJpa.findById(documento)
                .orElseThrow(() -> new IllegalArgumentException("Miembro no encontrado"));

        if (dto.nombre() != null) entity.setNombre(dto.nombre());
        if (dto.salario() != null && dto.salario().compareTo(BigDecimal.ZERO) > 0) {
            entity.setSalario(dto.salario().doubleValue());
        }
        if (dto.estado() != null) entity.setEstado(dto.estado());

        MemberEntity updated = memberRepositoryJpa.save(entity);
        return mapToDomain(updated);
    }

    // Mapeo a dominio
    private Member mapToDomain(MemberEntity entity) {
        return new Member(
                entity.getDocumento(),
                entity.getNombre(),
                BigDecimal.valueOf(entity.getSalario()),
                entity.getFechaAfiliacion(),
                Member.MemberStatus.valueOf(entity.getEstado())
        );
    }
}
