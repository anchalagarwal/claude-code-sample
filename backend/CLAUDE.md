# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
# Build
./mvnw clean package

# Run (requires Oracle DB — see Environment Variables below)
./mvnw spring-boot:run

# Run all tests
./mvnw test

# Run a single test class
./mvnw test -Dtest=ExportProfileServiceTest

# Run a single test method
./mvnw test -Dtest=ExportProfileServiceTest#shouldCreateProfile
```

The app starts on `http://localhost:8080/api`. Swagger UI is at `http://localhost:8080/api/swagger-ui.html`.

## Environment Variables

The app connects to Oracle DB via these env vars (defaults shown):

| Variable      | Default    |
|---------------|------------|
| `DB_HOST`     | localhost  |
| `DB_PORT`     | 1521       |
| `DB_SERVICE`  | XEPDB1     |
| `DB_USER`     | export_app |
| `DB_PASS`     | secret     |

`ddl-auto: validate` — the database schema must exist before the app starts. SQL scripts belong in `db/`.

## Architecture

### Core Concept

An **ExportProfile** defines how to generate an Excel file. Each profile owns a list of **ColumnMappings**, where every mapping binds an Excel column (by zero-based index) to an **Oracle stored function call**. At export time, the app calls each `dbFunctionName` with its `dbFunctionParams` (stored as a JSON CLOB) to populate that column's data. This means business logic for data retrieval lives in Oracle functions, not in Java.

### Data Model

`EXPORT_PROFILES` → `COLUMN_MAPPINGS` (one-to-many, `CascadeType.ALL`, `orphanRemoval = true`)

- `ExportProfile` uses `addColumnMapping()` / `clearColumnMappings()` helpers to manage the bidirectional association — do not manipulate the collection directly.
- `ColumnMapping` has a unique constraint on `(EXPORT_PROFILE_ID, EXCEL_COLUMN_INDEX)`.
- `dbFunctionParams` is a CLOB column mapped as `@Lob`; treat its content as raw JSON when serializing (note `@JsonRawValue` on `ColumnMappingDto`).
- Column ordering uses `displayOrder ASC, excelColumnIndex ASC` (enforced both at the JPA `@OrderBy` level and in `ColumnMappingRepository` query method names).

### Layer Conventions

| Layer | Notes |
|-------|-------|
| Entities | Lombok `@Getter @Setter @NoArgsConstructor` — no `@EqualsAndHashCode` to avoid Hibernate proxy issues |
| DTOs | Immutable `@Value @Builder @Jacksonized` for responses; mutable `@Data` for requests |
| Repositories | Use `findByIdWithMappings` (LEFT JOIN FETCH) when you need column mappings — avoids N+1 |
| Exceptions | All mapped to RFC 9457 `ProblemDetail` in `GlobalExceptionHandler`. Use `ExportProfileNotFoundException` for missing profiles, `OracleFunctionException` for DB function failures, `IllegalArgumentException` for bad input |

### API & CORS

- All routes are prefixed `/api` (context path) then `/v1/...` (versioning).
- CORS is configured for `http://localhost:4200` (Angular dev server) on `/v1/**` only.
- The frontend lives in `../frontend/`.

### Key Dependencies

- **Apache POI 5.2.5** (`poi-ooxml`) — Excel generation
- **ojdbc11 23.4.0 + ucp** — Oracle JDBC with connection pooling (HikariCP wrapping UCP)
- **SpringDoc 2.5.0** — OpenAPI 3 / Swagger UI
