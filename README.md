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
- Maven
- MongoDB

---

## 📁 Estrutura do Projeto

```text
src/main/java
│
├── adapters
│   ├── in
│   │   └── controller
│   │
│   └── out
│       ├── client
│       ├── repository
│       └── mapper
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

### Cadastrar Cliente

```http
POST /customer
```

### Exemplo de Requisição

```json
{
  "name": "Kayo Santana",
  "cpf": "12345678900",
  "zipCode": "50740-000"
}
```

---

### Buscar Cliente por ID

```http
GET /customer/{customerId}
```

### Exemplo

```http
GET /customer/123
```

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

### Clonar o Projeto

```bash
git clone https://github.com/KayoLeanndro/Client-API-kafka-mongo.git
```

### Entrar no Diretório

```bash
cd Client-API-kafka-mongo
```

### Executar com Maven

```bash
mvn spring-boot:run
```

### Gerar Artefato

```bash
mvn clean install
```

### Executar JAR

```bash
java -jar target/api-client-cpf-kafka.jar
```

---

## 📈 Melhorias Futuras

- Implementação de Testes Unitários.
- Implementação de Testcontainers.
- Docker e Docker Compose.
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
