package com.mahdi.memberapi.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.mahdi.memberapi.entity.Member;

public interface MemberRepo extends JpaRepository<Member, Long>{
    
}
