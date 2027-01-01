# AGENTS.md

Kotlin + Spring Boot 4, Gradle Kotlin DSL.

## Commands
- From `src/server`, `sh gradlew build` must pass before a task is done. If you could not run it, say so.
- `sh gradlew ktlintCheck` checks style. `sh gradlew ktlintFormat` applies formatting.

## Never
- Weaken or delete tests to pass, suppress checks without explanation, or commit secrets.
- Add dependencies or change public APIs or security config without asking.

## Design
- Package by feature, no cycles. web -> service -> persistence.
- Keep JPA mappings and the PostgreSQL bootstrap schema in `../sql/createTable.sql` aligned. For schema changes, account for existing databases because Compose runs the bootstrap scripts only when it initializes a fresh database.
- Services and components with public methods implement an interface, in a separate file. KDoc the contract there. Callers depend on the interface.
- Other features use only those interfaces, never repositories or entities.
- Exempt from interfaces: controllers, DTOs, entities, config, Spring Data repositories.

## Code
- No `!!`. Constructor injection only.
- `@Transactional` on services. Checked exceptions do not roll back by default.
- Entities are not `data class`es and never leave the service layer.
- Validation on DTOs uses `@field:`.
- No `runCatching` around suspending calls.
- Use the Jackson 2 APIs already configured in `JacksonConfig`, including `com.fasterxml.jackson.databind`.
- Keep diffs limited to the task.

## Tests
- Test behaviour and failure paths. Bug fixes start with a failing test.
- Reuse `IntegrationTestBase` for service integration tests with the H2 `test` profile. Verify PostgreSQL-specific SQL or mappings against PostgreSQL as well.
- Use MockK for external boundaries and `@MockitoBean` where a Spring test needs to override a bean.
- Protected endpoints test 401, 403 and access to another user's data.
- No `Thread.sleep`.

## Security
- Authorise access to the resource, not just the role.
- Never log credentials or personal data.
- Set timeouts on outbound calls. Paginate lists.
