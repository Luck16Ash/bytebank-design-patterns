# ByteBank Design Patterns API

API REST de contas digitais para demonstrar padrões GoF e recursos do Spring.

## Stack

Java 21 · Spring Boot 4.2.0 · Spring Web MVC · Spring Data JPA · Bean Validation · H2 · JUnit 5.

## Padrões

- **Strategy:** `AccountOperation`, `DepositOperation` e `WithdrawOperation` encapsulam comportamentos.
- **Simple Factory:** `OperationFactory` seleciona a estratégia pelo `OperationType`.
- **Repository:** `AccountRepository` abstrai a persistência via Spring Data JPA.
- **Dependency Injection:** Spring injeta repositório e estratégias.
- **DTO/Records:** contratos REST não expõem entidades JPA.

## Executar

Requisitos: JDK 21 e Maven 3.9+.

```bash
mvn spring-boot:run
```

H2 persiste em `./data/bytebank`.

Console: `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:file:./data/bytebank`
- Usuário: `sa`
- Senha: vazia

## API

### Criar conta

```bash
curl -X POST http://localhost:8080/api/accounts \
  -H "Content-Type: application/json" \
  -d '{"owner":"Luca","openingBalance":100.00}'
```

### Depositar

```bash
curl -X POST http://localhost:8080/api/accounts/UUID/operations \
  -H "Content-Type: application/json" \
  -d '{"type":"DEPOSIT","amount":50.00}'
```

### Sacar

```bash
curl -X POST http://localhost:8080/api/accounts/UUID/operations \
  -H "Content-Type: application/json" \
  -d '{"type":"WITHDRAW","amount":25.00}'
```

### Consultar conta

```http
GET http://localhost:8080/api/accounts/UUID
```

Substitua `UUID` pelo identificador retornado na criação da conta.

## Testes

```bash
mvn test
```

## Próximas evoluções

- Spring Security/JWT
- Histórico de operações
- Idempotência
- Auditoria
- Testcontainers
- OpenAPI
