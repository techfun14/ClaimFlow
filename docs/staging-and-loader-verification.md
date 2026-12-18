# ClaimFlow Phase 1 — Staging Slice and Loader Verification

This document describes the implementation added for the two Week 2 deliverables. It does not claim that a remote staging deployment or Loader verification has already been completed.

## 1. First working slice

### User flow

1. A user enters the company code, work email and password on the React login page.
2. The frontend calls `GET /api/auth/me` and `GET /api/claims` using HTTP Basic authentication.
3. The backend authenticates the user against `app_user`, `organisation` and `app_role`.
4. The backend derives the company ID from the authenticated database principal. The frontend cannot choose or override the company ID for claim queries.
5. `GET /api/claims` returns only claims where `claim.company_id` matches the authenticated user's company ID. An organisation with no claims receives `200 OK` and `[]`.

### Endpoints

| Method | Endpoint | Authentication | Purpose |
|---|---|---|---|
| GET | `/actuator/health` | Public | Service health check |
| GET | `/api/auth/me` | Required | Authenticated user and company context |
| GET | `/api/claims` | Required | Claims belonging to the authenticated company |

### Local startup

1. Copy `.env.example` to `.env` and change the local passwords.
2. Run `docker compose up --build -d` from the repository root.
3. Check `docker compose ps` and `docker compose logs -f backend`.
4. Open `http://localhost:8080`.

The database migrations create the organisation, branch, role, user, claim and stage-history tables through the repository's existing Flyway scripts. The V3–V7 files in this checkout are empty; V8 creates the missing business tables.

### Initial staging account

The repository does not contain a confirmed staging user or client credentials. To create the first staging company/branch/admin account, configure the following environment variables in the deployment secret store:

- `CLAIMFLOW_BOOTSTRAP_ENABLED=true`
- `CLAIMFLOW_BOOTSTRAP_COMPANY_NAME`
- `CLAIMFLOW_BOOTSTRAP_COMPANY_CODE`
- `CLAIMFLOW_BOOTSTRAP_BRANCH_NAME`
- `CLAIMFLOW_BOOTSTRAP_BRANCH_CODE`
- `CLAIMFLOW_BOOTSTRAP_USER_NAME`
- `CLAIMFLOW_BOOTSTRAP_EMAIL`
- `CLAIMFLOW_BOOTSTRAP_PASSWORD` (minimum 12 characters)

The bootstrap runs transactionally and uses BCrypt for the password hash. It upserts the initial company, branch, ADMIN role and user. Disable `CLAIMFLOW_BOOTSTRAP_ENABLED` after the first account is provisioned. Do not commit the actual password or production values to Git.

### Security/deployment notes

- This first slice uses HTTP Basic authentication to keep the initial API small. Credentials remain in React component memory and are cleared on logout; a browser refresh requires signing in again.
- Do not expose this Basic-auth API over plain public HTTP. Put staging behind HTTPS (for example, the team's approved TLS ingress/reverse proxy) before sharing the URL.
- The compose file intentionally does not publish PostgreSQL, Redis or RabbitMQ ports to the host.
- Replace all local compose passwords in the staging secret store. Do not use `.env.example` values in staging.
- Confirm the team's required identity-provider, session/token and deployment standards before treating this as production-ready authentication.

## 2. Loader repeat-import verification

The supplied repository snapshot currently contains no Loader implementation, Loader API/controller, client CSV fixture or import-report schema. Therefore this deliverable cannot be executed against the actual Loader from this snapshot. Do not report it as passed until the Loader owner supplies the running endpoint, agreed report format and an approved synthetic/client test file.

### Required execution

1. Record the source CSV filename, checksum, byte size and physical data-row count (excluding the header).
2. Submit the exact same file once and save the job ID, row report and database counts.
3. Wait for the job to finish; do not start the second run while the first is still processing.
4. Submit the identical file again and save the second job ID, row report and database counts.
5. Compare the persisted member state before and after the second run; check for duplicate business keys and unintended updates.
6. Reconcile every source row to exactly one documented outcome according to the client's rules: loaded, corrected, rejected, or an explicitly defined already-processed/skipped outcome.

### Minimum assertions

- `source_data_rows = loaded + corrected + rejected` only if the approved report defines those outcomes as mutually exclusive and exhaustive. If repeat imports have an `already_exists`/`skipped` result, include it in the reconciliation formula.
- Both runs reference the same source file checksum.
- The second run does not create duplicate member records.
- The final persisted member state is unchanged by an identical replay, except for explicitly approved audit/job metadata.
- Each row has one stable outcome and a useful reason for corrected/rejected rows.
- The report totals match the row-level detail and source file row count.

### Evidence to retain

- Sanitised CSV checksum and row count.
- Both import job IDs and timestamps.
- First and second row-level reports.
- Before/after database counts grouped by the agreed member business key.
- A short pass/fail record for each assertion.

Use synthetic or approved anonymised member data only. Never put real member details in Git or screenshots shared outside the authorised project team.
