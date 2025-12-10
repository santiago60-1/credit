package com.coopcredit.infrastructure.persistence.jpa.member;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepositoryJpa extends JpaRepository<MemberEntity, String> {
    boolean existsByDocumento(String documento);
}
