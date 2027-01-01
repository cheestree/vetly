# AGENTS.md

Kotlin + Spring Boot 4, Gradle Kotlin DSL.

## Commands
- `./gradlew build` must pass before a task is done. If you could not run it, say so.
- `./gradlew ktlintFormat` formats.

## Never
- Edit a merged migration, weaken or delete tests to pass, suppress checks without explanation, or commit secrets.
- Add dependencies or change public APIs or security config without asking.

## Design
- Package by feature, no cycles. web -> service -> persistence.
- Services and components with public methods implement an interface, in a separate file. KDoc the contract there. Callers depend on the interface.
- Other features use only those interfaces, never repositories or entities.
- Exempt from interfaces: controllers, DTOs, entities, config, Spring Data repositories.

## Code
- No `!!`. Constructor injection only.
- `@Transactional` on services. Checked exceptions do not roll back by default.
- Entities are not `data class`es and never leave the service layer.
- Validation on DTOs uses `@field:`.
- No `runCatching` around suspending calls.
- Use `RestClient`, `@MockitoBean`, and `tools.jackson.databind`.
- Keep diffs limited to the task.

## Tests
- Test behaviour and failure paths. Bug fixes start with a failing test.
- Testcontainers, not H2. MockK for external boundaries.
- Protected endpoints test 401, 403 and access to another user's data.
- No `Thread.sleep`.

## Security
- Authorise access to the resource, not just the role.
- Never log credentials or personal data.
- Set timeouts on outbound calls. Paginate lists.