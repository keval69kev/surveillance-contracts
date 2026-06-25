# surveillance-contracts

Shared library for the surveillance platform: the JPA entities, Kafka payload POJOs, and DTOs that
both [streamprocess](https://github.com/keval69kev/streamprocess) (producer) and
[surveillance-backend](https://github.com/keval69kev/surveillance-backend) (gateway) depend on, so
the data contracts can't drift between them.

Contents:
- `entity/` — `AlertEntity`, `CrowdCountEntity`, `CameraEntity` (Postgres tables)
- `model/` — `PersonSighting`, `SightingFields` (Qdrant person-sighting payload schema)
- `message/` — `AlertMessage`, `CrowdMessage` (Kafka payloads)

This is a plain library jar (no Spring Boot plugin) — just `jakarta.persistence-api` +
`jackson-annotations`.

## Build / install
The two apps resolve this from your local Maven repo, so build it **first**:
```bash
./mvnw -q -DskipTests install     # installs to ~/.m2
```
