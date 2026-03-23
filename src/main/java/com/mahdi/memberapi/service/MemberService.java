package com.mahdi.memberapi.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.mahdi.memberapi.dto.MemberDTO;
import com.mahdi.memberapi.entity.Address;
import com.mahdi.memberapi.entity.Member;
import com.mahdi.memberapi.repository.AddressRepo;
import com.mahdi.memberapi.repository.MemberRepo;

@Service
public class MemberService {

    private final MemberRepo memberRepo;
    private final AddressRepo addressRepo;

    public MemberService(MemberRepo memberRepo, AddressRepo addressRepo) {
        this.memberRepo = memberRepo;
        this.addressRepo = addressRepo;
    }

    public List<Member> getAllMembers() {
        return memberRepo.findAll();
    }

    public Optional<Member> getMemberById(Long id) {
        return memberRepo.findById(id);
    }

    public Member createMember(MemberDTO dto) {
        if (dto.getFirstName() == null || dto.getFirstName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "firstName är obligatoriskt");
        }
        if (dto.getLastName() == null || dto.getLastName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "lastName är obligatoriskt");
        }
        if (dto.getEmail() == null || dto.getEmail().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "email är obligatoriskt");
        }
        if (dto.getDateOfBirth() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "dateOfBirth är obligatoriskt");
        }
        if (dto.getAddressId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "addressId är obligatoriskt");
        }

        Address address = addressRepo.findById(dto.getAddressId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Adress med id " + dto.getAddressId() + " hittades inte"));

        Member member = new Member();
        member.setFirstName(dto.getFirstName());
        member.setLastName(dto.getLastName());
        member.setEmail(dto.getEmail());
        member.setPhone(dto.getPhone());
        member.setDateOfBirth(dto.getDateOfBirth());
        member.setAddress(address);

        return memberRepo.save(member);
    }

    public Member replaceMember(Long id, MemberDTO dto) {
        Member existing = memberRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Medlem med id " + id + " hittades inte"));

        if (dto.getFirstName() == null || dto.getFirstName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Förnamn är obligatoriskt");
        }
        if (dto.getLastName() == null || dto.getLastName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Efternamn är obligatoriskt");
        }
        if (dto.getEmail() == null || dto.getEmail().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email är obligatoriskt");
        }
        if (dto.getDateOfBirth() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Födelsedaturm är obligatoriskt");
        }
        if (dto.getAddressId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Addressen är obligatoriskt");
        }

        Address address = addressRepo.findById(dto.getAddressId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Adress med id " + dto.getAddressId() + " hittades inte"));

        existing.setFirstName(dto.getFirstName());
        existing.setLastName(dto.getLastName());
        existing.setEmail(dto.getEmail());
        existing.setPhone(dto.getPhone());
        existing.setDateOfBirth(dto.getDateOfBirth());
        existing.setAddress(address);

        return memberRepo.save(existing);
    }

    public Member patchMember(Long id, MemberDTO dto) {
        Member existing = memberRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Medlem med id " + id + " hittades inte"));

        if (dto.getFirstName() != null && !dto.getFirstName().isBlank()) {
            existing.setFirstName(dto.getFirstName());
        }
        if (dto.getLastName() != null && !dto.getLastName().isBlank()) {
            existing.setLastName(dto.getLastName());
        }
        if (dto.getEmail() != null && !dto.getEmail().isBlank()) {
            existing.setEmail(dto.getEmail());
        }
        if (dto.getPhone() != null) {
            existing.setPhone(dto.getPhone());
        }
        if (dto.getDateOfBirth() != null) {
            existing.setDateOfBirth(dto.getDateOfBirth());
        }
        if (dto.getAddressId() != null) {
            Address address = addressRepo.findById(dto.getAddressId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Adress med id " + dto.getAddressId() + " hittades inte"));
            existing.setAddress(address);
        }

        return memberRepo.save(existing);
    }

    
    public void deleteMember(Long id) {
        if (!memberRepo.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Medlem med id " + id + " hittades inte");
        }
        memberRepo.deleteById(id);
    }
}