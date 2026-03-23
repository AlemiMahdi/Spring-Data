package com.mahdi.memberapi.config;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.mahdi.memberapi.entity.Address;
import com.mahdi.memberapi.entity.Member;
import com.mahdi.memberapi.repository.AddressRepo;
import com.mahdi.memberapi.repository.MemberRepo;

@Component
public class DataLoader implements CommandLineRunner{
    private final MemberRepo memberRepo;
    private final AddressRepo addressRepo;

    public DataLoader(MemberRepo memberRepo, AddressRepo addressRepo){
        this.memberRepo = memberRepo;
        this.addressRepo = addressRepo;
    }

    @Override
    public void run(String... args) throws Exception {
        Address address1 = new Address(null, "Allmogevägen 31", "177 57", "Stockholm");
        Address address2 = new Address(null, "Hammarvägen 56", "177 77", "Järfälla");
        addressRepo.save(address1);
        addressRepo.save(address2);

        Member m1 = new Member(null, "Mahdi", "Alemi", address1, "mahdi.alemi@email.com", "0770707060", LocalDate.of(1997, 03, 21));
        Member m2 = new Member(null, "Annie", "Lööf", address1, "annie_loof@email.com", "076546755", LocalDate.of(1983, 07, 16));
        Member m3 = new Member(null, "Sara", "Larsson", address2, "sara@example.com", "0703333333", LocalDate.of(1992,3,3));
        Member m4 = new Member(null, "Johan", "Nilsson", address2, "johan@example.com", "0704444444", LocalDate.of(1993,4,4));
        Member m5 = new Member(null, "Lisa", "Karlsson", address2, "lisa@example.com", null, LocalDate.of(1994,5,5));
        memberRepo.save(m1);
        memberRepo.save(m2);
        memberRepo.save(m3);
        memberRepo.save(m4);
        memberRepo.save(m5);
    }

}
