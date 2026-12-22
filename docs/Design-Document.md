# ClaimFlow – Design Document

## 1. Organisation

### 1.1 Overview

ClaimFlow is designed as a multi-company Claims Management System. It must support multiple organisations within a single application.

Arogya Mitra TPA Services Private Limited, Hyderabad, is the first organisation using the system.

### 1.2 Organisation Structure

Each organisation will have:

- Its own organisation record.
- Its own branches.
- Its own users.
- Its own claims and related business records.

### 1.3 Data Isolation

The system must ensure that each organisation's data remains separate and secure.

Users belonging to one organisation must not be able to access another organisation's records.

If a user attempts to access another organisation's record, the system must return a "Not Found" response.

### 1.4 Insurer Separation

Arogya Mitra handles claims for four insurance companies.

An Insurer Viewer must only be able to view claims belonging to their assigned insurer. They must not access another insurer's members or claims.

### 1.5 Business Requirements

- R1: Support multiple organisations with their own branches and users.
- R2: Users must be associated with their roles and working branches.
- Multi-company isolation must be enforced as specified in Annexure A.2.

## 2. Branch

### 2.1 Overview

Each organisation in ClaimFlow can have multiple branches.

Arogya Mitra TPA Services Private Limited will maintain its branch information within the system.

### 2.2 Branch Structure

- Each branch must belong to an organisation.
- Each branch must have its own branch record.
- Branches must be associated with the correct organisation.
- A branch must not access another organisation's data.

### 2.3 User and Branch Association

- Users must be associated with their working branches.
- User access must follow the organisation and branch assignments.
- Claim activities must maintain an audit history showing the branch involved.

### 2.4 Pending Clarifications

The following details require confirmation:

- Complete list of Arogya Mitra branches.
- Branch names and addresses.
- Whether a user can be assigned to multiple branches.
- Whether users can access claims across branches.

## 3. User Roles

### 3.1 Overview

ClaimFlow supports six user roles within the Arogya Mitra organisation. Each role has specific responsibilities and access permissions based on business requirements.

The system must enforce role-based access control to ensure users can perform only the actions permitted for their assigned roles.

### 3.2 Defined User Roles

1. Administrator
   - Manages users.
   - Manages lists and limits.

2. Desk Executive
   - Registers cashless requests.
   - Checks claim documents.
   - Enters hospital bills.

3. Medical Officer
   - Reviews claims.
   - Approves initial amounts.
   - Raises queries.
   - Recommends denial.
   - Approves deductions.

4. Senior Medical Officer
   - Handles approvals above ₹2,00,000.
   - Has authority to deny claims.
   - Provides a reason for denial from a fixed list.

5. Insurer Viewer
   - Views claims belonging only to their assigned insurer.
   - Has read-only access.
   - Cannot view another insurer's members or claims.

6. Accounts
   - Views approved amounts.
   - Accesses insurer reports.

### 3.3 Access Control Rules

- Each user must have an assigned role.
- Each user must be associated with the branches they work for.
- Users must access only the information permitted by their role and organisation.
- Insurer Viewers must only access their own insurer's claims and members.
- Only Senior Medical Officers can deny claims.
- Denial must include a reason selected from a fixed list.
- Every claim modification must record the user, timestamp and branch.
- Another company's users must not be able to access Arogya Mitra records.

### 3.4 Role-Based Permissions

The system must enforce permissions on the backend, not merely hide restricted actions on the user interface.

## 4. Claim Numbering

### 4.1 Overview

ClaimFlow must generate unique claim numbers for every registered cashless claim.

Claim numbering must be maintained independently for each branch and financial year.

### 4.2 Number Generation Rules

- Each branch must maintain its own claim number sequence.
- Each branch must maintain a separate claim number sequence for each financial year.
- Duplicate claim numbers are not allowed.
- Gaps in the claim number sequence are not allowed.
- The system must handle multiple simultaneous claim registrations safely.
- Claim numbers must be generated automatically by the system.

### 4.3 Concurrent Registration

When multiple users register claims simultaneously, the system must ensure that each claim receives a unique and consecutive number.

For example, if 20 claims are registered at the same time, the system must generate 20 consecutive claim numbers without duplicates or gaps.

### 4.4 Cancellation of Claims

If a claim is registered by mistake, it must be cancelled with a reason.

The original claim number must be retained and must never be reused.

### 4.5 Audit Requirements

The system must maintain claim registration and modification history for auditing purposes.

## 5. Stage Sequence

### 5.1 Overview

ClaimFlow uses a fixed sequence of stages to manage cashless claims from registration to closure.

Every claim must follow the defined stage sequence. The system must prevent users from skipping stages or performing invalid stage transitions.

### 5.2 Defined Claim Stages

The claim moves through the following stages:

1. Registered – A new cashless claim is registered in the system.
2. Under Review – The claim is reviewed by the medical team.
3. Query Raised – Additional information is requested from the hospital.
4. Initially Approved – The initial claim amount is approved.
5. Enhancement Requested – The hospital requests an increase in the approved amount.
6. Final Bill Received – The hospital submits the final bill.
7. Finally Approved or Denied – The claim receives its final decision.
8. Closed – The claim reaches its closing stage.

### 5.3 Stage Transition Rules

- A claim must follow the defined stage sequence.
- No stage can be skipped.
- Invalid stage transitions must be rejected by the system.
- Only a Senior Medical Officer can deny a claim.
- Every denial must include a reason selected from a fixed list.
- A closed claim can be reopened within 15 days of closing, with a reason.
- The system must enforce valid stage transitions according to the approved workflow.

### 5.4 Query Handling

When a query is raised, the one-hour response clock must stop until the hospital replies.

The system must record the time taken for the first response, excluding the query period.

### 5.5 Claim History and Audit

The system must maintain the complete history of every claim stage transition.

Each history entry must record:

- Previous stage.
- New stage.
- User who performed the action.
- Date and time of the action.

The claim history must be available for auditing purposes.

## 6. Module Ownership and Responsibilities

This section defines the allocation of ClaimFlow modules among the project team members. Each member is responsible for the development, implementation, testing, and documentation of their assigned modules.

| Module       | Owner          |
| ------------ | -------------- |
| Registration | Abinayashree B |
| Documents    | Ch Hema durga  |
| Numbering    | Utkarsh Jain   |
| Calculation  | Utkarsh Jain   |
| Stages       | Ch Hema durga  |
| Loader       | Abinayashree B |
## 7. Claim Registration and Cover Validation

### 7.1 Overview

A claim must be registered against an existing member record in the client's data.

### 7.2 Cover Validation Rule

The system must validate the member's insurance cover using the claim admission date. Cover is valid from the start date through the end date, inclusive. If the admission date falls outside this period, claim registration must be rejected.

### 7.3 Validation Outcomes

- If the admission date is within the cover period, claim registration is allowed.
- If the admission date is before the cover start date or after the cover end date, claim registration is refused with an appropriate error message.

### 7.4 Testing

- Claim registration succeeds when cover is in force on the admission date.
- Claim registration is rejected when cover is not in force on the admission date.