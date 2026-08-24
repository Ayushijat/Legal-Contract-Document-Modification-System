package com.example.legal_contract_management.service;

import com.example.legal_contract_management.dto.ContractRequest;
import com.example.legal_contract_management.dto.ContractResponse;
import com.example.legal_contract_management.entity.Contract;
import com.example.legal_contract_management.entity.User;
import com.example.legal_contract_management.repository.ContractRepository;
import com.example.legal_contract_management.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ContractServiceImpl implements ContractService{

    private final ContractRepository contractRepository;
    private final UserRepository userRepository;

    public ContractServiceImpl(
            ContractRepository contractRepository,
            UserRepository userRepository
    ){
        this.contractRepository = contractRepository;
        this.userRepository = userRepository;
    }


    @Override
    public ContractResponse createContract(ContractRequest request) {
        User user = userRepository.findById(request.getCreatedBy())
                .orElseThrow(()->new RuntimeException("User not found"));

        Contract contract = new Contract();

        contract.setContractNumber(request.getContractNumber());
        contract.setTitle(request.getTitle());
        contract.setContractType(request.getContractType());
        contract.setStatus(request.getStatus());
        contract.setCreatedBy(user);

        contract.setCreatedAt(LocalDateTime.now());
        contract.setUpdatedAt(LocalDateTime.now());

        Contract savedContract = contractRepository.save(contract);
        return mapToResponse(savedContract);

    }

    @Override
    public List<ContractResponse> getAllContracts() {
        return contractRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ContractResponse getContractById(Long id) {
        Contract contract = contractRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Contract not found"));

        return mapToResponse(contract);
    }

    @Override
    public ContractResponse updateContract(Long id, ContractRequest request) {
        Contract contract = contractRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Contract not found"));

        User user = userRepository.findById(request.getCreatedBy())
                .orElseThrow(()->new RuntimeException("user not found"));

        contract.setContractNumber(request.getContractNumber());
        contract.setTitle(request.getTitle());
        contract.setContractType(request.getContractType());
        contract.setStatus(request.getStatus());
        contract.setCreatedBy(user);

        contract.setUpdatedAt(LocalDateTime.now());
        Contract updatedContract = contractRepository.save(contract);
        return mapToResponse(updatedContract);
    }

    @Override
    public void deleteContract(Long id) {
        if(!contractRepository.existsById(id)){
            throw new RuntimeException("User not found");
        }
        contractRepository.deleteById(id);

    }

    public ContractResponse mapToResponse(Contract contract){
        return new ContractResponse(
                contract.getId(),
                contract.getContractNumber(),
                contract.getTitle(),
                contract.getContractType(),
                contract.getStatus(),
                contract.getCreatedBy().getId(),
                contract.getCreatedAt(),
                contract.getUpdatedAt()
        );
    }


}
