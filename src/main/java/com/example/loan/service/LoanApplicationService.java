package com.example.loan.service;

import com.example.loan.model.LoanApplication;
import com.example.loan.repository.LoanApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LoanApplicationService {

    @Autowired
    private LoanApplicationRepository loanApplicationRepository;

    public List<LoanApplication> getAllLoanApplications() {
        return loanApplicationRepository.findAll();
    }

    public Optional<LoanApplication> getLoanApplicationById(Long id) {
        return loanApplicationRepository.findById(id);
    }

    public LoanApplication saveLoanApplication(LoanApplication loanApplication) {
        // In a real scenario, this would involve complex validation logic
        // and interaction with stored procedures.
        loanApplication.setStatus("Submitted"); // Initial status
        return loanApplicationRepository.save(loanApplication);
    }

    public LoanApplication updateLoanApplicationStatus(Long id, String status) {
        Optional<LoanApplication> optionalLoanApplication = loanApplicationRepository.findById(id);
        if (optionalLoanApplication.isPresent()) {
            LoanApplication loanApplication = optionalLoanApplication.get();
            loanApplication.setStatus(status);
            return loanApplicationRepository.save(loanApplication);
        } else {
            throw new RuntimeException("Loan Application not found with id " + id);
        }
    }
}