# ClaimFlow — Claims Management System

A full-stack cashless health insurance claims management application built to streamline claim registration, policy validation, approval workflows, document management and claim settlement calculations.

> **Project status:** Phase 1 — Claims Core  
> **Project type:** Java Full Stack Development  
> **Domain:** Healthcare Insurance / Third-Party Administration

---

## Table of Contents

1. [Overview](#1-overview)
2. [Business Requirements](#2-business-requirements)
3. [Core Functional Modules](#3-core-functional-modules)
4. [Technology Stack](#4-technology-stack)
5. [System Architecture](#5-system-architecture)
6. [Project Structure](#6-project-structure)
7. [Getting Started](#7-getting-started)
8. [Environment Configuration](#8-environment-configuration)
9. [Application Services](#9-application-services)
10. [Development Workflow](#10-development-workflow)
11. [Testing Strategy](#11-testing-strategy)
12. [Security and Data Protection](#12-security-and-data-protection)
13. [Current Scope and Limitations](#13-current-scope-and-limitations)
14. [Future Enhancements](#14-future-enhancements)
15. [Contributing](#15-contributing)

---

## 1. Overview

ClaimFlow is a claims administration system designed to support the cashless health insurance claim lifecycle.

The application provides a centralised platform for managing organisations, insurers, policies, members, cashless claims, approvals, documents and claim calculations.

The system aims to address common operational challenges such as:

- Time-consuming member and policy verification.
- Inconsistent claim deduction calculations.
- Manual tracking of available sum-insured balances.
- Lack of structured claim-stage tracking.
- Limited visibility into claim processing history.
- Manual member-data imports and reconciliation.

The primary objective is to improve processing consistency, data accuracy, operational visibility and auditability through a structured, rule-driven application.

### Project Objectives

- Validate member coverage before claim registration.
- Maintain accurate policy and sum-insured information.
- Enforce predefined claim lifecycle transitions.
- Standardise claim approval and bill-processing rules.
- Maintain traceable records of claim-related activities.
- Support reliable and repeatable member-data imports.

---

## 2. Business Requirements

### 2.1 Organisation and Access Management

- Support multiple organisations within a common application.
- Maintain organisation-specific branches and users.
- Implement role-based access control.
- Restrict users to the records they are authorised to access.
- Maintain traceability of user activities.

### 2.2 Member and Policy Management

- Manage insurers, corporate policies, members and family relationships.
- Support member searches using relevant identifying information.
- Maintain member-specific coverage periods.
- Support individual and family-floater sum-insured arrangements.
- Validate coverage using the applicable admission date.

### 2.3 Cashless Claim Registration

- Register cashless claims against eligible members.
- Validate member coverage before registration.
- Validate hospital eligibility for cashless processing.
- Generate unique claim reference numbers.
- Ensure claim numbering remains consistent during concurrent registrations.

### 2.4 Claim Lifecycle Management

- Manage claims through predefined processing stages.
- Support claim review, queries, initial approvals, enhancements and final decisions.
- Prevent invalid or unauthorised stage transitions.
- Maintain a complete claim history with user and timestamp information.

### 2.5 Document Management

- Attach relevant documents to claims.
- Validate document size and actual file type.
- Maintain mandatory document requirements.
- Prevent final approval when required documents are missing.

### 2.6 Claim Approval and Calculation

- Support initial claim approvals and enhancement requests.
- Process final bills at the individual line-item level.
- Apply non-payable deductions.
- Apply room-rent limits and applicable proportionate deductions.
- Apply co-payment rules after applicable deductions.
- Ensure the final approved amount does not exceed the available sum-insured balance.

### 2.7 Member Data Import

- Import member records through background processing.
- Validate and normalise incoming data.
- Generate row-level import results.
- Identify successfully loaded, corrected and rejected records.
- Support idempotent imports to avoid duplicate processing.

### 2.8 Audit and Operational Tracking

- Record claim processing activities.
- Track the time taken to provide the first response.
- Preserve historical information for audit purposes.
- Provide explainable, line-by-line claim calculations.

---

## 3. Core Functional Modules

| Module | Responsibility |
|---|---|
| Organisation Management | Organisation, branch and tenant management |
| User Management | Users, roles and access control |
| Policy Management | Insurers, corporate policies and coverage |
| Member Management | Member records and family relationships |
| Claim Registration | Cashless claim creation and validation |
| Claim Workflow | Claim stages and transition rules |
| Document Management | Claim attachments and validation |
| Approval Management | Initial approvals and enhancements |
| Claim Calculation | Deduction and payable amount calculation |
| Data Import | Background member-data loading |
| Audit Management | Claim history and activity tracking |

---

## 4. Technology Stack

### Backend

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- Spring Validation
- Maven

### Frontend

- React 19
- TypeScript
- Vite
- HTML5
- CSS3
- npm

### Database and Infrastructure

- PostgreSQL
- Flyway — Database migrations
- Redis — Caching and supporting operations
- RabbitMQ — Asynchronous messaging
- Docker and Docker Compose — Local infrastructure

### Testing and Quality

- JUnit 5
- Testcontainers
- Maven testing tools

### Version Control and Collaboration

- Git
- GitHub
- Pull Requests
- GitHub Actions

---

## 5. System Architecture

ClaimFlow follows a client-server architecture.

```text
             React + TypeScript
                    |
                    | HTTP / REST API
                    |
             Spring Boot Backend
                    |
       +------------+------------+
       |            |            |
   Controllers   Services   Security
       |            |            |
       +------------+------------+
                    |
              Repositories
                    |
                PostgreSQL
                    |
        +-----------+-----------+
        |                       |
      Redis                  RabbitMQ
```

### Backend Layer Responsibilities

| Layer | Responsibility |
|---|---|
| Controller | Handles HTTP requests and responses |
| Service | Contains business logic and rules |
| Repository | Handles database operations |
| Entity | Represents persistent domain data |
| DTO | Defines API request and response structures |
| Security | Handles authentication and authorisation |
| Validation | Validates incoming data |
| Configuration | Manages application infrastructure |

---

## 6. Project Structure

```text
ClaimFlow/
│
├── backend/
│   └── ClaimCore/
│       ├── src/
│       │   ├── main/
│       │   │   ├── java/
│       │   │   └── resources/
│       │   │       ├── application.properties
│       │   │       └── application.yml
│       │   │
│       │   └── test/
│       │       └── java/
│       │
│       ├── pom.xml
│       ├── mvnw
│       └── mvnw.cmd
│
├── frontend/
│   ├── public/
│   ├── src/
│   │   ├── assets/
│   │   ├── App.tsx
│   │   ├── App.css
│   │   ├── index.css
│   │   └── main.tsx
│   │
│   ├── package.json
│   └── vite.config.ts
│
├── docker-compose.yml
├── .env.example
├── .gitignore
└── README.md
```

---

## 7. Getting Started

### Prerequisites

Install the following before running the application:

- Java Development Kit 21
- Node.js and npm
- Docker Desktop
- Git
- IntelliJ IDEA or another Java IDE
- Visual Studio Code or another frontend editor

Verify your installations:

```bash
java -version
node -v
npm -v
docker --version
git --version
```

### Step 1: Clone the Repository

```bash
git clone <repository-url>
cd ClaimFlow
```

### Step 2: Start Infrastructure Services

Start PostgreSQL, Redis and RabbitMQ using Docker Compose:

```bash
docker compose up -d
```

Check running containers:

```bash
docker compose ps
```

### Step 3: Start the Backend

Open a terminal inside the backend project directory:

```bash
cd backend/ClaimCore
```

Run the Spring Boot application:

**Windows PowerShell:**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux / macOS:**

```bash
./mvnw spring-boot:run
```

### Step 4: Start the Frontend

Open another terminal:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Start the development server:

```bash
npm run dev
```

Vite will display the local frontend URL in the terminal.

---

## 8. Environment Configuration

Application configuration should be maintained separately from source code wherever possible.

Typical configuration values include:

| Configuration | Purpose |
|---|---|
| Database URL | PostgreSQL connection |
| Database username | Database authentication |
| Database password | Database authentication |
| Redis host and port | Redis connectivity |
| RabbitMQ host and port | Message broker connectivity |
| Application port | Backend server port |

Use `.env.example` to document required environment variables without including actual credentials.

**Important:** Never commit real passwords, access tokens, private keys, production connection strings or confidential client data.

---

## 9. Application Services

The application uses supporting infrastructure services for its backend operations.

| Service | Purpose |
|---|---|
| PostgreSQL | Persistent application data |
| Redis | Caching and supporting fast data access |
| RabbitMQ | Asynchronous task processing and messaging |
| Flyway | Version-controlled database schema migrations |
| Docker Compose | Local infrastructure orchestration |

---

## 10. Development Workflow

The project uses Git and GitHub for version control and team collaboration.

### Branching Strategy

- `main` — Stable and integrated code.
- `feature/*` — New functionality.
- `bugfix/*` — Bug fixes.

### Typical Workflow

1. Pull the latest changes from `main`.
2. Create a feature branch.
3. Implement the assigned functionality.
4. Run relevant tests.
5. Commit changes with meaningful messages.
6. Push the feature branch.
7. Open a Pull Request.
8. Get the changes reviewed before merging.

Example:

```bash
git checkout main
git pull origin main

git checkout -b feature/member-management

git add .
git commit -m "Add member management module"

git push -u origin feature/member-management
```

---

## 11. Testing Strategy

Testing is an important part of ensuring the correctness and reliability of the application.

### Unit Testing

JUnit 5 is used to test individual components and business logic.

Examples:

- Member coverage validation.
- Claim-stage transition validation.
- Claim-number generation rules.
- Claim calculation rules.
- Data validation.

### Integration Testing

Testcontainers is used to support integration tests against real infrastructure dependencies in controlled test environments.

Examples:

- PostgreSQL repository integration.
- Database migration verification.
- Transaction and persistence behaviour.
- Messaging integration.

### Business Rule Testing

Critical business rules should have automated tests, particularly:

- Invalid coverage must prevent claim registration.
- Concurrent claim registrations must generate unique sequential numbers.
- Family sum-insured balances must not be exceeded.
- Invalid claim-stage transitions must be rejected.
- Claim calculations must match expected results.
- Repeated imports must not create duplicate changes.
- Organisation-level data isolation must be enforced.

---

## 12. Security and Data Protection

The application is designed with security and data protection as important considerations.

Key principles:

- Role-based access control.
- Organisation-level data isolation.
- Server-side validation of business operations.
- Secure handling of authentication credentials.
- Protection of personally identifiable information.
- No sensitive information in application logs.
- No real client records in public repositories or test fixtures.
- Auditable claim-related activities.

---

## 13. Current Scope and Limitations

Phase 1 focuses on the core cashless claims management workflow.

### Included in Phase 1

- Organisation and user management.
- Member and policy management.
- Cashless claim registration.
- Claim-stage management.
- Document validation.
- Initial approval and enhancement workflows.
- Final bill processing.
- Claim calculations.
- Member-data import and reporting.
- Audit history.

### Outside the Initial Release

- Reimbursement claim processing.
- Direct payment processing to hospitals.
- Medical coding and package-rate management.
- Member enrolment screens.

These areas may be considered in future releases, subject to project requirements.

---

## 14. Future Enhancements

Potential areas for future improvement include:

- Extended reimbursement claim workflows.
- Advanced operational dashboards.
- Enhanced reporting and analytics.
- Additional insurer integrations.
- Improved notification and communication workflows.
- Extended workflow automation.

These are potential enhancements, not commitments for the current release.

---

## 15. Contributing

Contributions should follow the project's agreed team workflow.

1. Work on an assigned feature or bug.
2. Follow the existing project structure and coding conventions.
3. Keep business logic in the service layer.
4. Add appropriate tests for new functionality.
5. Avoid committing credentials or confidential information.
6. Submit changes through a Pull Request for review.

---

## Project Disclaimer

ClaimFlow is developed as part of a software development internship project.

This repository contains a sanitised technical overview and project implementation materials. It intentionally excludes confidential client documentation, personal information, proprietary datasets, internal communications and non-public operational details.

All sample data used for development and testing should be synthetic or appropriately anonymised.
---

## Phase 1 staging slice and Loader verification

Implementation notes, local startup, staging bootstrap configuration, API details, security limitations and the repeat-import verification procedure are documented in [`docs/staging-and-loader-verification.md`](docs/staging-and-loader-verification.md).

The first working slice provides authenticated company-scoped claims retrieval. The Loader repeat-import check remains pending until the Loader implementation, approved test CSV and report schema are available in the repository.
