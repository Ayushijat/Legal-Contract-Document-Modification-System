package com.example.legal_contract_management.service;

import com.example.legal_contract_management.dto.ContractRequest;
import com.example.legal_contract_management.dto.ContractResponse;

import java.util.List;

public interface ContractService {

    ContractResponse createContract(ContractRequest request);
    List<ContractResponse> getAllContracts();
    ContractResponse getContractById(Long id);
    ContractResponse updateContract(Long id,ContractRequest request);
    void deleteContract(Long id);
}
