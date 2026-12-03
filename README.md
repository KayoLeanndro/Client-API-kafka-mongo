# 🚀 Cliente API

Projeto desenvolvido para estudo e aplicação da **Arquitetura Hexagonal (Ports and Adapters)** utilizando **Spring Boot**, **MongoDB**, **Apache Kafka** e integração com APIs externas.

---

## 📋 Objetivo

O objetivo deste projeto é demonstrar uma aplicação desacoplada, seguindo os princípios da Arquitetura Hexagonal, separando regras de negócio da infraestrutura e permitindo maior facilidade de manutenção, testes e evolução.

---

## 🏛️ Arquitetura da Solução

A aplicação é responsável pelo gerenciamento de clientes e possui integração com serviços externos para enriquecimento e validação de informações.

### Fluxo da Aplicação

1. Recebe uma requisição para cadastro de cliente.
2. Consulta uma API externa de endereço através do CEP informado.
3. Persiste os dados do cliente no MongoDB.
4. Publica um evento no Kafka.
5. O microsserviço de validação de CPF consome a mensagem.
6. O resultado da validação pode ser reenviado por meio de eventos.

---

## 📐 Arquitetura

```text
                     +------------------+
                     | API DE ENDEREÇO  |
                     +--------+---------+
                              ^
                              |
                              |
+----------+        +---------+---------+
|  Kafka   |------->|    API CLIENTE    |
+----------+        +---------+---------+
                              |
                              |
            +-----------------+----------------+
            |                                  |
            v                                  v
      +-----------+                    +--------------+
      |   Kafka   |                    |   MongoDB    |
      +-----+-----+                    +--------------+
            |
            v
+----------------------+
| API DE VALIDAÇÃO CPF |
+----------------------+
```

---

## 🛠️ Tecnologias Utilizadas

- Java 17
- Spring Boot
- Spring Web
- Spring Data MongoDB
- OpenFeign
- Apache Kafka
- MapStruct
- Lombok
- Gradle
- MongoDB
- Docker / Docker Compose
- WireMock

---

## 📁 Estrutura do Projeto

```text
src/main/java
│
├── adapters
│   ├── in
│   │   ├── consumer      (consumer Kafka)
│   │   └── controller
│   │
│   └── out
│       ├── client        (Feign - API de endereço)
│       └── repository
│
├── application
│   ├── core
│   │   ├── domain
│   │   └── usecase
│   │
│   └── ports
│       ├── in
│       └── out
│
├── config
```

---

## 🔷 Camadas da Arquitetura Hexagonal

### Domain

Contém as entidades de negócio.

Exemplos:

- Customer
- Address

---

### Ports In

Interfaces que representam as entradas da aplicação.

Exemplos:

- InsertCustomerInputPort
- FindCustomerByIdInputPort

---

### Ports Out

Interfaces que representam dependências externas.

Exemplos:

- InsertCustomerOutputPort
- FindCustomerByIdOutputPort
- FindAddressByZipCodeOutputPort

---

### Use Cases

Implementam as regras de negócio da aplicação.

Exemplos:

- InsertCustomerUseCase
- FindCustomerByIdUseCase

---

### Adapters In

Responsáveis por receber requisições externas.

Exemplo:

- CustomerController

---

### Adapters Out

Responsáveis pelas integrações externas.

Exemplos:

- MongoDB
- Kafka
- API de Endereço

---

## 🌐 Endpoints

Base URL: `http://localhost:8081/api/v1/customers`

| Método | Rota | Descrição | Resposta |
|--------|------|-----------|----------|
| `POST` | `/api/v1/customers` | Cadastra um cliente | `200 OK` |
| `GET` | `/api/v1/customers/{customerId}` | Busca um cliente pelo ID | `200 OK` / `404 Not Found` |
| `PUT` | `/api/v1/customers/{customerId}` | Atualiza um cliente | `204 No Content` |
| `DELETE` | `/api/v1/customers/{customerId}` | Remove um cliente | `200 OK` |

### Corpo da Requisição (POST e PUT)

Todos os campos são obrigatórios.

```json
{
  "name": "Kayo Santana",
  "cpf": "12345678900",
  "zipCode": "38400000"
}
```

> O `zipCode` precisa existir no WireMock (veja `lib/wiremock/mappings`). CEPs disponíveis: `38400000` e `38400001`.

### Exemplo de Resposta (GET)

```json
{
  "name": "Kayo Santana",
  "addressResponse": {
    "street": "Rua Hexagonal",
    "city": "Uberlândia",
    "state": "Minas Gerais"
  },
  "cpf": "12345678900",
  "isValidCpf": false
}
```

---

## 📨 Tópicos Kafka

| Tópico | Papel | Conteúdo |
|--------|-------|----------|
| `tp-cpf-validation` | Producer: publicado ao cadastrar um cliente | CPF do cliente (texto) |
| `tp-cpf-validated` | Consumer (group `santana`): recebe o resultado da validação | JSON com `id`, `name`, `zipCode`, `cpf`, `isValidCpf` |

---

## 🔄 Fluxo de Cadastro

```text
Controller
    ↓
Use Case
    ↓
Consulta CEP
    ↓
MongoDB
    ↓
Publica evento Kafka
    ↓
Serviço de Validação de CPF
```

---

## ✅ Benefícios da Arquitetura Hexagonal

- Baixo acoplamento.
- Alta testabilidade.
- Maior facilidade para manutenção.
- Regras de negócio independentes de frameworks.
- Facilidade para trocar banco de dados ou integrações.
- Melhor organização da aplicação.

---

## ▶️ Como Executar

### Pré-requisitos

- Java 17+
- Docker e Docker Compose

### Portas Utilizadas

| Serviço | Porta | Acesso |
|---------|-------|--------|
| API Cliente | 8081 | http://localhost:8081 |
| WireMock (API de endereço) | 8082 | http://localhost:8082 |
| Mongo Express | 8083 | http://localhost:8083 (usuário `admin` / senha `pass`) |
| Kafdrop (UI do Kafka) | 9000 | http://localhost:9000 |
| Kafka | 9092 | `localhost:9092` |
| MongoDB | 27017 | `localhost:27017` (usuário `root` / senha `example`) |
| Zookeeper | 2181 | `localhost:2181` |

### 1. Clonar o Projeto

```bash
git clone https://github.com/KayoLeanndro/Client-API-kafka-mongo.git
cd Client-API-kafka-mongo
```

### 2. Subir a Infraestrutura (Kafka, Zookeeper, Kafdrop e MongoDB)

```bash
cd docker-local
docker compose up -d
```

### 3. Subir o WireMock (API de endereço)

Em outro terminal, a partir da raiz do projeto:

```bash
cd lib/wiremock
java -jar wiremock-standalone-3.13.2.jar --port 8082
```

Os mocks ficam em `lib/wiremock/mappings`. Para testar:

```bash
curl http://localhost:8082/addresses/38400000
```

### 4. Executar a Aplicação

Na raiz do projeto:

```bash
# Linux / macOS
./gradlew bootRun

# Windows
gradlew.bat bootRun
```

### Gerar e Executar o JAR

```bash
./gradlew build
java -jar build/libs/api-client-cpf-kafka-0.0.1-SNAPSHOT.jar
```

### 5. Testar

```bash
# Cadastrar
curl -X POST http://localhost:8081/api/v1/customers   -H "Content-Type: application/json"   -d '{"name":"Kayo Santana","cpf":"12345678900","zipCode":"38400000"}'

# Buscar (use o ID gerado no MongoDB)
curl http://localhost:8081/api/v1/customers/{customerId}
```

Depois do cadastro, a mensagem publicada aparece no tópico `tp-cpf-validation` no Kafdrop, e o cliente fica salvo no banco `hexagonal` (visível no Mongo Express).

### 🍃 Acessar o MongoDB

Os dados ficam no banco **`hexagonal`**.

**Pelo navegador (Mongo Express):** acesse http://localhost:8083 com usuário `admin` e senha `pass`.

**Pelo terminal (mongosh dentro do container):**

```bash
docker exec -it docker-local-mongo-1 mongosh -u root -p example --authenticationDatabase admin
```

```js
use hexagonal
show collections
db.customer.find().pretty()
```

**Por uma ferramenta visual (MongoDB Compass, DBeaver etc.):**

```
mongodb://root:example@localhost:27017/?authSource=admin
```

> Alterou o `docker-compose.yml`? Rode `docker compose up -d` na pasta `docker-local` para recriar os containers com a nova configuração.

### Parar a Infraestrutura

```bash
cd docker-local
docker compose down
```

---

## 📈 Melhorias Futuras

- Implementação de Testes Unitários.
- Implementação de Testcontainers.
- Dockerizar a aplicação.
- Swagger / OpenAPI.
- Tratamento Global de Exceções.
- Observabilidade com Micrometer.
- Prometheus e Grafana.
- Autenticação JWT.
- CI/CD com GitHub Actions.

---

## 👨‍💻 Autor

**Kayo Santana**

Projeto desenvolvido para estudo de:

- Arquitetura Hexagonal
- Microsserviços
- Apache Kafka
- MongoDB
- Spring Boot

---
⭐ Se este projeto ajudar você a entender Arquitetura Hexagonal, deixe uma estrela no repositório.
