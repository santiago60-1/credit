package com.coopcredit.application.controller;

import com.coopcredit.application.dto.member.MemberDTO;
import com.coopcredit.application.service.member.MemberService;
import com.coopcredit.domain.model.member.Member;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    // Registrar nuevo miembro
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MemberDTO> createMember(@RequestBody MemberDTO dto) {
        Member created = memberService.createMember(dto);
        return new ResponseEntity<>(MemberDTO.fromDomain(created), HttpStatus.CREATED);
    }

    // Listar todos los miembros (solo ADMIN)
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<MemberDTO>> getAllMembers() {
        List<MemberDTO> list = memberService.getAllMembers()
                .stream()
                .map(MemberDTO::fromDomain)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    // Obtener miembro por documento (ADMIN o el propio miembro)
    @GetMapping("/{documento}")
    @PreAuthorize("hasRole('ADMIN') or #documento == authentication.principal.username")
    public ResponseEntity<MemberDTO> getMember(@PathVariable String documento) {
        Member member = memberService.getMemberByDocumento(documento);
        return ResponseEntity.ok(MemberDTO.fromDomain(member));
    }

    // Actualizar miembro (ADMIN o el propio miembro)
    @PutMapping("/{documento}")
    @PreAuthorize("hasRole('ADMIN') or #documento == authentication.principal.username")
    public ResponseEntity<com.coopcredit.application.dto.member.MemberDTO> updateMember(@PathVariable String documento, @RequestBody MemberDTO dto) {
        Member updated = memberService.updateMember(documento, dto);
        return ResponseEntity.ok(MemberDTO.fromDomain(updated));
    }
}
