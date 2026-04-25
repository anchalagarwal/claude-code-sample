# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Repository Layout

```
backend/    Spring Boot 3.2.5 / Java 21 REST API (Maven)
frontend/   Angular app (directory scaffold only — files not yet created)
db/         SQL schema scripts (empty placeholder)
```

The backend has its own `backend/CLAUDE.md` with full commands, environment variables, architecture details, and layer conventions — read it before touching backend code.

## Backend (quick reference)

Run all commands from `backend/`:

```bash
./mvnw clean package          # build
./mvnw spring-boot:run        # run (requires Oracle DB env vars)
./mvnw test                   # all tests
./mvnw test -Dtest=ClassName  # single test class
```

API base: `http://localhost:8080/api/v1/...`  
Swagger UI: `http://localhost:8080/api/swagger-ui.html`

Requires Oracle DB — connection configured via `DB_HOST`, `DB_PORT`, `DB_SERVICE`, `DB_USER`, `DB_PASS` (defaults: `localhost:1521/XEPDB1`, user `export_app`). Schema must exist before startup (`ddl-auto: validate`); SQL belongs in `db/`.

## Frontend (Angular scaffold)

Directory structure under `frontend/src/app/`:

- `core/` — interceptors, models, services (singleton, app-wide)
- `features/` — `profile-list`, `profile-form`, `profile-detail` (routed feature modules)
- `shared/` — `column-mapping-form`, `confirm-dialog` components; pipes

Dev server runs on `http://localhost:4200` (proxied to backend via CORS on `/v1/**`).

## Key Cross-Cutting Concerns

- **Oracle stored functions** drive all data retrieval at export time — business logic lives in the DB, not Java.
- **`dbFunctionParams`** is a JSON CLOB; use `@JsonRawValue` on DTOs and treat it as opaque JSON.
- All errors return RFC 9457 `ProblemDetail` — do not change the exception → handler mapping in `GlobalExceptionHandler` without updating both sides.
- When fetching an `ExportProfile` with its mappings, always use `findByIdWithMappings` (LEFT JOIN FETCH) to avoid N+1.
