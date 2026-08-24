package com.example.legal_contract_management.repository;

import com.example.legal_contract_management.entity.Approval;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApprovalRepository extends JpaRepository<Approval,Long> {

}
