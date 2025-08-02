# Enterprise Loan Origination System

## Project Title: Enterprise Loan Origination System
## Tech Stack: Java, Spring Boot, MS SQL Server, Bash, Stored Procedures
## Owner: Bishal Thakur
## Last Updated: August 2025

## 1. Overview
The Enterprise Loan Origination System is a configurable, rule-driven platform designed to simulate the loan origination workflow commonly used in financial institutions. The system allows administrators to define, update, and deploy loan validation rules and process configurations dynamically using SQL configuration tables and stored procedures.

## 2. Objective
To build a modular, testable loan origination system that separates logic from deployment using configurable SQL-driven parameters. The aim is to allow dynamic control of loan workflows without redeploying application code, simulating enterprise flexibility and compliance needs.

## 3. Features
### Admin-Driven Configuration:
Admins can adjust loan types, thresholds, eligibility criteria, and process stages via SQL config tables.
### Dynamic Rule Validation:
Validation logic for loan requests is encapsulated in stored procedures to enforce complex business rules.
### Workflow Simulation:
Supports multi-stage loan application workflows (e.g., submission, eligibility check, risk analysis, approval).
### Automated Testing:
Bash scripts automate testing in a virtualized environment, covering rule updates, workflow transitions, and edge case validations.
### Modular Deployment:
Configuration changes are loaded at runtime, enabling deployment of new workflows without code recompilation.

## 4. Functional Requirements
* Admin panel for inserting/updating config parameters (simulated via SQL queries).
* REST APIs for loan application submission, status tracking, and admin control.
* Stored procedures to:
    * Validate loan eligibility.
    * Route application based on criteria (e.g., amount, risk score).
    * Audit trail for configuration changes and application flow.
* Bash automation for:
    * Database initialization.
    * Test run execution with predefined scenarios.

## 5. Non-Functional Requirements
* **Scalability:** Modular design supports addition of new loan types and stages.
* **Maintainability:** Clear separation between business rules (in DB) and application code (Java).
* **Testability:** System fully testable via CLI using Bash scripts.
* **Performance:** Stored procedures optimized to reduce validation time under high load conditions.

## 6. Architecture Diagram
User \u2194 REST API (Spring Boot) \u2194 Service Layer \u2194 SQL Server (Config Tables + Stored Procedures)

## 7. Sample Config Table (Loan Rules)
| Loan Type | Min Amount | Max Amount | Credit Score Required | Interest Rate |
|---|---|---|---|---|
| Personal | 10,000 | 500,000 | 700 | 12% |

## 8. Test Plan
* **Unit Tests:** Java-based tests for API endpoints.
* **Integration Tests:** Validate DB interaction and stored procedure outputs.
* **Automation Tests:** Shell scripts running sequences of loan applications with assertions.