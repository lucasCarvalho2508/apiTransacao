# API de Transacoes e Estatisticas

API REST desenvolvida em Java 21 com Spring Boot para registrar transacoes, limpar o historico e calcular estatisticas das transacoes realizadas nos ultimos segundos.

As transacoes ficam armazenadas somente em memoria. Ao reiniciar a aplicacao, todas as transacoes sao descartadas.

## Tecnologias

- Java 21
- Spring Boot 4.1.3
- Spring Web MVC
- Springdoc OpenAPI
- Maven
- Lombok

## Requisitos

- JDK 21 ou superior
- Maven Wrapper incluido no projeto

Nao e necessario instalar Maven separadamente.

## Executando o projeto

Na raiz do projeto, execute:

### Windows

```powershell
.\mvnw.cmd spring-boot:run
```

### Linux ou macOS

```bash
./mvnw spring-boot:run
```

A API sera iniciada em:

```text
http://localhost:8080
```

Tambem e possivel gerar e executar o arquivo JAR:

```powershell
.\mvnw.cmd clean package
java -jar target/desafioItau-0.0.1-SNAPSHOT.jar
```

## Documentacao interativa

Com a aplicacao em execucao, acesse:

- Swagger UI: http://localhost:8080/swagger-ui/index.html
- Contrato OpenAPI: http://localhost:8080/v3/api-docs

## Modelo de dados

### Transacao

```json
{
  "valor": 150.75,
  "dataHora": "2026-12-02T20:19:56.667-03:00"
}
```

| Campo | Tipo | Obrigatorio | Descricao |
| --- | --- | --- | --- |
| `valor` | number | Sim | Valor da transacao. Nao pode ser negativo. |
| `dataHora` | string (OffsetDateTime) | Sim | Data e hora da transacao no formato ISO 8601. Nao pode estar no futuro. |

Exemplo de formatacao ISO 8601:

```text
2026-12-02T20:19:56.667-03:00
2026-12-02T23:19:56Z
```

### Estatisticas

```json
{
  "count": 2,
  "sum": 250.75,
  "avg": 125.375,
  "min": 100.00,
  "max": 150.75
}
```

| Campo | Tipo | Descricao |
| --- | --- | --- |
| `count` | integer | Quantidade de transacoes no intervalo. |
| `sum` | number | Soma dos valores das transacoes. |
| `avg` | number | Media dos valores das transacoes. |
| `min` | number | Menor valor encontrado. |
| `max` | number | Maior valor encontrado. |

Quando nao existem transacoes no intervalo, todos os campos numericos retornam `0`, incluindo `0.0` para os campos Double.

## Endpoints

### Registrar uma transacao

```http
POST /transacao
Content-Type: application/json
```

Corpo da requisicao:

```json
{
  "valor": 150.75,
  "dataHora": "2026-12-02T20:19:56.667-03:00"
}
```

Resposta de sucesso:

```text
201 Created
```

Exemplo com PowerShell:

```powershell
$body = @{
  valor = 150.75
  dataHora = (Get-Date).ToUniversalTime().ToString("yyyy-MM-dd'T'HH:mm:ssK")
} | ConvertTo-Json

Invoke-RestMethod `
  -Method Post `
  -Uri "http://localhost:8080/transacao" `
  -ContentType "application/json" `
  -Body $body
```

Exemplo com cURL:

```bash
curl -i -X POST http://localhost:8080/transacao \
  -H "Content-Type: application/json" \
  -d '{"valor":150.75,"dataHora":"2026-12-02T20:19:56.667-03:00"}'
```

Possiveis respostas:

| Status | Causa |
| --- | --- |
| `201` | Transacao criada e armazenada com sucesso. |
| `422` | O valor e negativo ou a data/hora esta no futuro. |

### Remover todas as transacoes

```http
DELETE /transacao
```

Remove todas as transacoes armazenadas em memoria.

Resposta de sucesso:

```text
200 OK
```

Exemplo com PowerShell:

```powershell
Invoke-RestMethod -Method Delete -Uri "http://localhost:8080/transacao"
```

Exemplo com cURL:

```bash
curl -i -X DELETE http://localhost:8080/transacao
```

### Consultar estatisticas

```http
GET /estatistica
```

Por padrao, consulta as transacoes dos ultimos 60 segundos.

Parametro opcional:

| Nome | Tipo | Padrao | Descricao |
| --- | --- | --- | --- |
| `intervaloBusca` | integer | `60` | Intervalo de busca em segundos. |

Exemplo no intervalo padrao:

```http
GET /estatistica
```

Exemplo no intervalo de 30 segundos:

```http
GET /estatistica?intervaloBusca=30
```

Exemplo com PowerShell:

```powershell
Invoke-RestMethod -Method Get `
  -Uri "http://localhost:8080/estatistica?intervaloBusca=60"
```

Exemplo com cURL:

```bash
curl "http://localhost:8080/estatistica?intervaloBusca=60"
```

Resposta de exemplo:

```json
{
  "count": 2,
  "sum": 250.75,
  "avg": 125.375,
  "min": 100.00,
  "max": 150.75
}
```

A aplicacao considera uma transacao dentro do intervalo quando sua `dataHora` foi posterior ao instante calculado por `agora menos intervaloBusca`. Transacoes exatamente no limite podem nao ser incluidas por esse criterio de comparacao estrita.

## Fluxo completo de exemplo

1. Limpe as transacoes existentes:

```bash
curl -X DELETE http://localhost:8080/transacao
```

2. Cadastre duas transacoes:

```bash
curl -X POST http://localhost:8080/transacao \
  -H "Content-Type: application/json" \
  -d '{"valor":100.00,"dataHora":"2026-12-02T20:19:56-03:00"}'

curl -X POST http://localhost:8080/transacao \
  -H "Content-Type: application/json" \
  -d '{"valor":150.75,"dataHora":"2026-12-02T20:20:10-03:00"}'
```

3. Consulte as estatisticas dos ultimos 60 segundos:

```bash
curl "http://localhost:8080/estatistica?intervaloBusca=60"
```

## Execucao dos testes

Na raiz do projeto:

```powershell
.\mvnw.cmd test
```

No Linux ou macOS:

```bash
./mvnw test
```

## Estrutura principal

```text
src/main/java/com/lucasCarvalho2508/desafioItau/
├── DesafioItauApplication.java
├── business/service/
│   ├── TransacaoService.java
│   └── EstatisticaService.java
├── controller/
│   ├── TransacaoController.java
│   ├── EstatisticasController.java
│   └── dto/
│       ├── TransacaoRequestDTO.java
│       └── EstatisticaDTO.java
└── infrastructure/exeption/
    └── UnprocessebleEntity.java
```

## Observacoes

- A API nao utiliza banco de dados.
- Os dados sao perdidos quando a aplicacao reinicia.
- O armazenamento em memoria nao foi projetado para execucao distribuida com varias instancias.
- Para uso em producao, seria necessario persistir as transacoes em banco de dados e adotar uma estrutura concorrente e thread-safe.
