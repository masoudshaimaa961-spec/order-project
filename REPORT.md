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

  ## Assignment Report Questions (API & UI Focus)

### 1. First Defect Found, How It Was Discovered, and How It Was Fixed
- Selected testing scope: API and UI tests only (with Student ID 202310650 included in test files).
- Main issue encountered during setup/CI: path mismatches in .github/workflows/ci.yml when running the Playwright test suites.
- Discovery & fix: observed path errors during workflow execution, updated the test paths in .github/workflows/ci.yml, and verified green runs on GitHub Actions.

### 2. Fastest vs. Slowest Test Level and Observed Durations
- In the GitHub Actions run (50323552768), ui-tests took 31s and api-tests took 33s (including environment/setup steps in each job).
- Generally, direct API checks are lighter than full browser UI flows, while full end-to-end/UI flows involve browser startup and page rendering.

### 3. Why ui-tests Runs Last and What Happens If Order Is Reversed
- ui-tests is configured with needs: api-tests so API verification runs first and confirms core endpoints work before running browser UI tests.
- If the order is reversed (running UI before API), UI tests can run and fail on backend/API issues before basic API health is confirmed, wasting browser setup time.

### 4. Changes Needed to Run Tests in the Pipeline
- Configured .github/workflows/ci.yml with api-tests and ui-tests jobs on ubuntu-latest with Java 25 and Node.js.
- Fixed workflow test paths, waited for the backend service (http://localhost:8080) to be ready before running Playwright UI tests, and added artifact upload (e2e/playwright-report/) on UI failure.

### 5. Unexpected Test Failures and Root Causes
- Path/configuration issues in .github/workflows/ci.yml initially prevented smooth test execution until paths and execution steps were aligned with the repository layout (e2e).

