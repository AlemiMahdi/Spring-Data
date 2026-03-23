package com.mahdi.memberapi.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mahdi.memberapi.dto.MemberDTO;
import com.mahdi.memberapi.dto.MemberPageDTO;
import com.mahdi.memberapi.entity.Member;
import com.mahdi.memberapi.service.MemberService;

@RestController
@RequestMapping("/mypages/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping
    public ResponseEntity<List<MemberPageDTO>> getMembers() {
        List<MemberPageDTO> members = memberService.getAllMembers()
                .stream()
                .map(m -> new MemberPageDTO(
                        m.getFirstName(),
                        m.getLastName(),
                        m.getAddress() != null
                                ? m.getAddress().getStreet() + ", " + m.getAddress().getPostalCode() + " " + m.getAddress().getCity()
                                : null,
                        m.getEmail(),
                        m.getPhone()
                ))
                .collect(Collectors.toList());

        return ResponseEntity.ok(members);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Member> updateMember(@PathVariable Long id,
                                               @RequestBody MemberDTO dto) {

        Member updated = memberService.replaceMember(id, dto);
        return ResponseEntity.ok(updated);
    }
}