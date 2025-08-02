package com.example.loan.service;

import com.example.loan.model.LoanApplication;
import com.example.loan.repository.LoanApplicationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LoanApplicationServiceTest {

    @Mock
    private LoanApplicationRepository loanApplicationRepository;

    @InjectMocks
    private LoanApplicationService loanApplicationService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllLoanApplications() {
        LoanApplication app1 = new LoanApplication();
        app1.setId(1L);
        app1.setLoanType("Personal");
        LoanApplication app2 = new LoanApplication();
        app2.setId(2L);
        app2.setLoanType("Auto");

        when(loanApplicationRepository.findAll()).thenReturn(Arrays.asList(app1, app2));

        List<LoanApplication> applications = loanApplicationService.getAllLoanApplications();

        assertNotNull(applications);
        assertEquals(2, applications.size());
        verify(loanApplicationRepository, times(1)).findAll();
    }

    @Test
    void getLoanApplicationById() {
        LoanApplication app = new LoanApplication();
        app.setId(1L);
        app.setLoanType("Personal");

        when(loanApplicationRepository.findById(1L)).thenReturn(Optional.of(app));

        Optional<LoanApplication> foundApp = loanApplicationService.getLoanApplicationById(1L);

        assertTrue(foundApp.isPresent());
        assertEquals("Personal", foundApp.get().getLoanType());
        verify(loanApplicationRepository, times(1)).findById(1L);
    }

    @Test
    void saveLoanApplication() {
        LoanApplication newApp = new LoanApplication();
        newApp.setLoanType("Home");
        newApp.setAmount(250000);
        newApp.setCreditScore(750);

        LoanApplication savedApp = new LoanApplication();
        savedApp.setId(1L);
        savedApp.setLoanType("Home");
        savedApp.setAmount(250000);
        savedApp.setCreditScore(750);
        savedApp.setStatus("Submitted");

        when(loanApplicationRepository.save(any(LoanApplication.class))).thenReturn(savedApp);

        LoanApplication result = loanApplicationService.saveLoanApplication(newApp);

        assertNotNull(result);
        assertEquals("Submitted", result.getStatus());
        verify(loanApplicationRepository, times(1)).save(newApp);
    }

    @Test
    void updateLoanApplicationStatus() {
        LoanApplication existingApp = new LoanApplication();
        existingApp.setId(1L);
        existingApp.setLoanType("Personal");
        existingApp.setStatus("Submitted");

        LoanApplication updatedApp = new LoanApplication();
        updatedApp.setId(1L);
        updatedApp.setLoanType("Personal");
        updatedApp.setStatus("Approved");

        when(loanApplicationRepository.findById(1L)).thenReturn(Optional.of(existingApp));
        when(loanApplicationRepository.save(any(LoanApplication.class))).thenReturn(updatedApp);

        LoanApplication result = loanApplicationService.updateLoanApplicationStatus(1L, "Approved");

        assertNotNull(result);
        assertEquals("Approved", result.getStatus());
        verify(loanApplicationRepository, times(1)).findById(1L);
        verify(loanApplicationRepository, times(1)).save(existingApp);
    }

    @Test
    void updateLoanApplicationStatusNotFound() {
        when(loanApplicationRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException thrown = assertThrows(RuntimeException.class, () -> {
            loanApplicationService.updateLoanApplicationStatus(1L, "Approved");
        });

        assertTrue(thrown.getMessage().contains("Loan Application not found"));
        verify(loanApplicationRepository, times(1)).findById(1L);
        verify(loanApplicationRepository, never()).save(any(LoanApplication.class));
    }
}