# Matchmaking Backend – Modular Monolith Sample

A reference Spring Boot backend for multi-dimensional matchmaking, demonstrating modular monolith structure, package layout, and testing approach.

## Package Structure (Modular Monolith)

```
com.example.matchmaking/
├── MatchmakingApplication.java
├── common/                          # Shared cross-cutting concerns
│   └── exception/
│       ├── ResourceNotFoundException.java
│       └── GlobalExceptionHandler.java
├── config/                          # Application-wide config (beans, security)
├── user/                            # USER domain module
│   ├── api/                         # Controllers (REST)
│   │   └── UserController.java
│   ├── domain/                      # Entities, value objects
│   │   └── User.java
│   ├── repository/                  # Data access
│   │   └── UserRepository.java
│   └── service/                     # Business logic
│       └── UserService.java
├── compatibility/                   # COMPATIBILITY domain module
│   ├── api/
│   │   ├── CompatibilityController.java
│   │   └── CompatibilityResponse.java
│   ├── dimension/                   # Pluggable dimension providers
│   │   ├── DimensionScoreProvider.java
│   │   ├── PsychologicalDimensionService.java
│   │   ├── ValuesDimensionService.java
│   │   ├── LifestyleDimensionService.java
│   │   ├── InterestsDimensionService.java
│   │   └── AstrologyDimensionService.java
│   ├── domain/
│   │   └── DimensionType.java
│   └── service/
│       └── CompatibilityEngine.java
└── matchmaking/                     # MATCHING domain module (orchestration)
    ├── api/
    │   └── MatchController.java
    ├── domain/
    │   └── UserMatchSummary.java    # Read model for match list
    └── service/
        └── MatchService.java
```

### Package Organization Principles

| Layer      | Responsibility | Visibility      |
|-----------|----------------|------------------|
| `api`     | REST endpoints, DTOs | Public (HTTP) |
| `service` | Business logic, orchestration | Internal |
| `repository` | Data access | Internal |
| `domain`  | Entities, enums | Shared across module |
| `dimension` | Pluggable scoring (in compatibility) | Internal |

- Each module is self-contained: controllers, services, repositories, domain.
- Modules depend on each other via **service interfaces** or direct service calls—avoid circular dependencies.
- `common` holds shared exceptions, utilities, and base config used by all modules.

---

## Testing Approach

### Unit Tests

- **Target**: Services, dimension providers, utilities.
- **Tools**: JUnit 5, Mockito.
- **Style**: Fast, no Spring context where possible; mock dependencies.

```text
src/test/java/.../user/service/UserServiceTest.java
src/test/java/.../compatibility/dimension/PsychologicalDimensionServiceTest.java
```

- **Coverage focus**: Branch coverage on business logic (validation, error paths, edge cases).

### Integration Tests

- **Target**: REST controllers, full HTTP → service → repository flow.
- **Tools**: `@SpringBootTest`, `MockMvc`, Testcontainers (PostgreSQL).
- **Base class**: `AbstractIntegrationTest` starts Postgres and configures datasource.

```text
src/test/java/.../user/api/UserControllerIntegrationTest.java
src/test/java/.../matchmaking/api/MatchControllerIntegrationTest.java
```

- Use `@DataJpaTest` only for repository-only tests when you need DB without full context.

### Coverage Strategy

| Type | Target | When |
|------|--------|------|
| Unit | 80%+ on services, dimension providers | Every commit |
| Integration | All public API endpoints | Every PR |
| E2E | Critical user flows | Release / nightly |

- **JaCoCo** report: `mvn test` → `target/site/jacoco/index.html`
- Exclude: DTOs, config classes, `*Application.java`
- Prioritize tests for compatibility engine, match service, and error handling.

### Running Tests

```bash
mvn test
```

Integration tests require Docker (for Testcontainers). If Docker is unavailable, skip them:

```bash
mvn test -DskipTests=false -Dtest='!*IntegrationTest'
```

---

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/users/{id}` | Get user by ID |
| GET | `/api/matches?userId=&limit=&minScore=` | Get matches for user |
| GET | `/api/compatibility?userA=&userB=&includeBreakdown=` | Get compatibility score (optionally with dimension breakdown) |

---

## Configuration

- `application.yml`: Main config (weights, cache, limits).
- Weights live in config and can be overridden per environment.
- Redis is optional; exclude `RedisAutoConfiguration` in tests.

---

## GitHub Layout

To use this as a reference repo:

1. Create a new repository and copy the `matchmaking-backend` folder as the root.
2. Add `.gitignore` for `target/`, `.idea/`, etc.
3. Add CI (e.g. GitHub Actions) to run `mvn test` and optionally enforce coverage.
4. Document environment variables for DB and Redis.

---

## Further Reading

- [Spring Boot best practices](https://spring.io/guides)
- [Modular monolith (Kamil Grzybek)](https://www.kamilgrzybek.com/design/modular-monolith-primer/)
- [Testcontainers for Java](https://www.testcontainers.org/)
