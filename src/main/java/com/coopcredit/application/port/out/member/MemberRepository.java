package com.coopcredit.application.port.out.member;

import com.coopcredit.domain.model.member.Member;
import java.util.Optional;
import java.util.List;

public interface MemberRepository {
    Member save(Member member);
    Optional<Member> findById(String id);
    boolean existsByDocumento(String documento);
    List<Member> findAll();
}
