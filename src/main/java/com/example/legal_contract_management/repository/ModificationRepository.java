package com.example.legal_contract_management.repository;

import com.example.legal_contract_management.entity.Modification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModificationRepository extends JpaRepository<Modification,Long> {
}
