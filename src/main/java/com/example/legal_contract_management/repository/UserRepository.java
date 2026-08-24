package com.example.legal_contract_management.repository;

import com.example.legal_contract_management.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {

}
