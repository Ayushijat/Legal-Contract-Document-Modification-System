package com.example.legal_contract_management.repository;

import com.example.legal_contract_management.entity.Clause;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClauseRepository extends JpaRepository<Clause,Long> {

}
