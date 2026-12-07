# ByteBank Design Patterns API

API REST de contas digitais para demonstrar padrões GoF e recursos do Spring.

## Stack
Java 21 · Spring Boot 4.2.0 · Spring Web MVC · Spring Data JPA · Bean Validation · H2 · JUnit 5.

## Padrões
- **Strategy:** `AccountOperation`, `DepositOperation` e `WithdrawOperation` encapsulam comportamentos.
- **Simple Factory:** `OperationFactory` seleciona a estratégia pelo `OperationType`.
- **Repository:** `AccountRepository` abstrai persistência via Spring Data JPA.
- **Dependency Injection:** Spring injeta repositório e estratégias.
- **DTO/Records:** contratos REST não expõem entidades JPA.

## Executar
Requisitos: JDK 21 e Maven 3.9+.
```bash
mvn spring-boot:run
```
H2 persiste em `./data/bytebank`. Console: `http://localhost:8080/h2-console`, JDBC URL `jdbc:h2:file:./data/bytebank`, usuário `sa`, senha vazia.

## API
Criar conta:
```bash
curl -X POST http://localhost:8080/api/accounts -H "Content-Type: application/json" -d '{"owner":"Luca","openingBalance":100.00}'
```
Depositar:
```bash
curl -X POST http://localhost:8080/api/accounts/UUID/operations -H "Content-Type: application/json" -d '{"type":"DEPOSIT","amount":50.00}'
```
Sacar: use `{"type":"WITHDRAW","amount":25.00}` no mesmo endpoint. Consultar: `GET /api/accounts/UUID`.

## Testes
```bash
mvn test
```
Próximas evoluções: Spring Security/JWT, histórico, idempotência, auditoria, Testcontainers e OpenAPI.
