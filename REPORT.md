# Project Verification & CI Report

## Student Information
- Student ID: 202310650
- Workspace Root: order-project
- Components: backend (Spring Boot / Java 25), e2e (Playwright API & UI Tests), .github/workflows/ci.yml (GitHub Actions CI)

## Summary of Completed Work
1. Workspace Organization: Grouped project directories (backend and e2e) cleanly inside order-project to prevent mixing with unrelated desktop files.
2. API Testing: Verified backend endpoints with Playwright API tests (tests/api/orders.spec.ts), confirming passing test execution (2 passed).
3. UI Testing: Implemented and fixed end-to-end UI tests in e2e/tests/ui/orders-ui.spec.ts using student ID 202310650, achieving zero TypeScript/editor diagnostics.
4. CI Pipeline Configuration: Added .github/workflows/ci.yml with sequential api-tests and ui-tests jobs running on ubuntu-latest with Java 25 (Temurin), Node.js 20, backend startup health checks, and Playwright HTML report artifact upload on UI failure.

## How to Run Locally
- Backend:
  `bash
  cd backend
  mvn spring-boot:run