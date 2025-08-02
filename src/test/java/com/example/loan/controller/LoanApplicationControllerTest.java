package com.example.loan.controller;

import com.example.loan.model.LoanApplication;
import com.example.loan.service.LoanApplicationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(LoanApplicationController.class)
public class LoanApplicationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LoanApplicationService loanApplicationService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllLoanApplications() throws Exception {
        LoanApplication app1 = new LoanApplication();
        app1.setId(1L);
        app1.setLoanType("Personal");
        app1.setStatus("Submitted");

        when(loanApplicationService.getAllLoanApplications()).thenReturn(Arrays.asList(app1));

        mockMvc.perform(get("/api/loan-applications"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].loanType").value("Personal"));
    }

    @Test
    void createLoanApplication() throws Exception {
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

        when(loanApplicationService.saveLoanApplication(any(LoanApplication.class))).thenReturn(savedApp);

        mockMvc.perform(post("/api/loan-applications")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newApp)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.loanType").value("Home"))
                .andExpect(jsonPath("$.status").value("Submitted"));
    }

    @Test
    void getLoanApplicationById() throws Exception {
        LoanApplication app = new LoanApplication();
        app.setId(1L);
        app.setLoanType("Personal");
        app.setStatus("Submitted");

        when(loanApplicationService.getLoanApplicationById(1L)).thenReturn(Optional.of(app));

        mockMvc.perform(get("/api/loan-applications/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.loanType").value("Personal"));
    }

    @Test
    void updateLoanApplicationStatus() throws Exception {
        LoanApplication existingApp = new LoanApplication();
        existingApp.setId(1L);
        existingApp.setLoanType("Personal");
        existingApp.setStatus("Submitted");

        LoanApplication updatedApp = new LoanApplication();
        updatedApp.setId(1L);
        updatedApp.setLoanType("Personal");
        updatedApp.setStatus("Approved");

        when(loanApplicationService.updateLoanApplicationStatus(1L, "Approved")).thenReturn(updatedApp);

        mockMvc.perform(put("/api/loan-applications/1/status")
                        .param("status", "Approved"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("Approved"));
    }
}