package com.mahdi.memberapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mahdi.memberapi.entity.Address;

public interface AddressRepo extends JpaRepository<Address, Long> {

}
