# 💰 CRUD Conta Bancária

Sistema completo de gerenciamento de contas bancárias com API REST, desenvolvido com Java e Spring Boot.

---

## 🚀 Tecnologias utilizadas

* Java 17
* Spring Boot
* Spring Data JPA
* HTML, CSS e JavaScript
* API REST
* Docker

---

## 📌 Funcionalidades

* ✅ Criar conta bancária
* 🔍 Buscar conta por ID
* ✏️ Atualizar dados do titular
* ❌ Deletar conta
* 💰 Controle de saldo
* ⚠️ Tratamento de exceções personalizado

---

## 🧠 Arquitetura

O projeto segue boas práticas de organização:

* Controller (camada de API)
* Service (regras de negócio)
* Repository (acesso a dados)
* Exception Handler (tratamento global de erros)

---

## ▶️ Como executar o projeto

### 🔹 Rodando localmente

```bash
./mvnw spring-boot:run
```

Acesse:
http://localhost:8080/contas

---

### 🔹 Rodando com Docker

```bash
./mvnw clean package
docker build -t crud-banco .
docker run -p 8080:8080 crud-banco
```

---

## 📂 Estrutura do projeto

```bash
src/
 ├── controller
 ├── service
 ├── repository
 ├── model
 ├── exception
```

---

## 📄 Exemplos de uso da API

### Criar conta

POST /contas

```json
{
  "titular": "João",
  "saldo": 1000
}
```

---

## 🎯 Objetivo do projeto

Este projeto foi desenvolvido com o objetivo de praticar:

* Desenvolvimento de APIs REST
* Estruturação de projetos com Spring Boot
* Integração com frontend
* Boas práticas de programação

---

## 👨‍💻 Autor

Phelipe Silva
🔗 GitHub: https://github.com/pimentaphelipe
