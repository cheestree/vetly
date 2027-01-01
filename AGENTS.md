# Vetly contributor instructions

## Local development

- `src/client` is the Expo Router app for web and native. `src/server` is the Kotlin Spring MVC API. `src/sql` contains PostgreSQL bootstrap and seed scripts.
- Follow the setup in [README.md](README.md), then run `docker compose up --build` or `podman compose up --build` from `src/` for full-stack development.
- Keep Firebase service-account keys, real credentials, and tokens out of commits, fixtures, and logs. Preserve local database volumes unless the user explicitly authorizes a reset.

## Expo client

- Keep route entry points in `app/`, feature UI in `components/<feature>/`, and reusable state or lifecycle logic in `hooks/`. Use PascalCase for components and `use*` for hooks. Reuse shared components and theme tokens for new UI.
- Put HTTP calls in the feature's `*.api.ts`, using `lib/axios.ts`, `api/Path.ts`, and the shared multipart builder in `api/Utils.ts` where applicable. Keep request and response types in the feature's `*.input.ts` and `*.output.ts` files and reuse the Zod schemas in `schemas/` for form validation.
- Preserve strict TypeScript. Type API results against their actual JSON shape. Narrow unknown values at boundaries and avoid introducing `any` or unchecked assertions to bypass type errors.
- For changed user flows, handle request failures before showing success. Verify shared UI and platform-sensitive behavior such as file picking or authentication on each affected platform.

## Spring API and PostgreSQL

- Define HTTP mappings in `http/api`, route constants in `http/path`, and request and response DTOs in `http/model`. Keep controllers focused on HTTP and delegation. Put business rules and transaction boundaries in services, and query predicates in repositories or specifications.
- Enforce role, ownership, or clinic membership server-side as required by the operation. Apply the same resource scope to lists, counts, detail reads, writes, and cached responses. For authorization changes, cover an allowed actor and an authenticated actor outside the resource scope.
- For API changes, verify the HTTP method, path, status, payload, IDs, nullability, and any query parameters or multipart part names across Spring, the Expo client, and [the OpenAPI snapshot](docs/api/endpoints.yml). Update affected consumers and documentation in the same change.
- For persistence changes, keep JPA mappings, PostgreSQL DDL, and affected seed data aligned. Verify affected reads and writes against PostgreSQL. The server test profile uses H2. Compose runs bootstrap scripts only when it initializes a fresh volume, so include an upgrade path for existing data when the schema changes.

## Verification

| Change | Checks |
| --- | --- |
| Server | From `src/server` with Java 21, run `bash ./gradlew ktlintCheck test`. To generate coverage, run `bash ./gradlew jacocoTestReport`. |
| Client | From `src/client`, install locked dependencies with `npm ci` as needed, then run `npm run lint` and `npx tsc --noEmit`. For affected Jest tests, run `npm test -- --watchAll=false`. |
| Local stack configuration | From `src/`, run `docker compose config --quiet`. For changes that affect both Compose providers, also check `podman compose config` where available. Smoke-test the affected startup or login flow. |

Keep formatting changes scoped to the files you touch. Add a focused regression test when changing behavior that existing tests do not cover. Report the checks you ran and any checks you could not complete.
