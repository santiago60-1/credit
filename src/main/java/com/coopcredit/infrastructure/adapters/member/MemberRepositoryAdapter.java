package com.coopcredit.infrastructure.adapters.member;

import com.coopcredit.application.port.out.member.MemberRepository;
import com.coopcredit.domain.model.member.Member;
import com.coopcredit.infrastructure.persistence.jpa.member.MemberEntity;
import com.coopcredit.infrastructure.persistence.jpa.member.MemberRepositoryJpa;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MemberRepositoryAdapter implements MemberRepository {

    private final MemberRepositoryJpa jpa;

    public MemberRepositoryAdapter(MemberRepositoryJpa jpa) {
        this.jpa = jpa;
    }

    @Override
    public Member save(Member member) {
        MemberEntity entity = toEntity(member);
        entity = jpa.save(entity);
        return toDomain(entity);
    }

    @Override
    public Optional<Member> findById(String id) {
        return jpa.findById(id).map(this::toDomain);
    }

    @Override
    public boolean existsByDocumento(String documento) {
        return jpa.existsByDocumento(documento);
    }

    @Override
    public List<Member> findAll() {
        return jpa.findAll().stream().map(this::toDomain).collect(Collectors.toList());
    }

    private MemberEntity toEntity(Member m) {
        MemberEntity e = new MemberEntity();
        // Map from domain Member to persistence MemberEntity using correct getter methods
        e.setDocumento(m.getDocumentId());
        e.setNombre(m.getFullName());
        e.setSalario(m.getSalary().doubleValue());
        e.setFechaAfiliacion(m.getMembershipDate());
        // Member.MemberStatus enum to String
        e.setEstado(m.getStatus() != null ? m.getStatus().name() : null);
        return e;
    }

    private Member toDomain(MemberEntity e) {
        // Reconstruct domain Member from entity using the correct domain constructor
        // Constructor: (documentId, fullName, salary, membershipDate, status)
        return new Member(
                e.getDocumento(),
                e.getNombre(),
                new java.math.BigDecimal(e.getSalario()),
                e.getFechaAfiliacion(),
                e.getEstado() != null ? Member.MemberStatus.valueOf(e.getEstado()) : Member.MemberStatus.INACTIVO
        );
    }
}
