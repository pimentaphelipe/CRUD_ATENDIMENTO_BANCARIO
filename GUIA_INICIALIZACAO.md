# 🚀 GUIA DE INICIALIZAÇÃO

## ✅ PRÉ-REQUISITOS

- [x] Java 21 instalado
- [x] MySQL rodando em localhost:3306
- [x] Banco de dados `banco_java` criado
- [x] Credenciais: root / admin

### ⚙️ Criar banco de dados (se não existir):

```sql
CREATE DATABASE banco_java;
```

---

## 🏃 INICIAR A APLICAÇÃO

### Opção 1: Com Maven Wrapper (Recomendado)

```bash
cd "C:\Users\joaop\Desktop\dev\simulando conta de Banco\spring.zp\banco"
.\mvnw.cmd spring-boot:run
```

### Opção 2: Construir e rodar JAR

```bash
cd "C:\Users\joaop\Desktop\dev\simulando conta de Banco\spring.zp\banco"
.\mvnw.cmd package -DskipTests
java -jar target/banco-0.0.1-SNAPSHOT.jar
```

---

## ✅ VERIFICAR SE ESTÁ RODANDO

Quando a aplicação iniciar, você verá:

```
2026-04-24 14:30:45.123   INFO 12345 --- [main] seubanco.banco.BancoApplication : Started BancoApplication in 3.456 seconds (JVM running for 4.123)
```

---

## 🔗 TESTAR A API

### Verificar Status:
```bash
curl http://localhost:8082/contas
```

Resposta esperada (pode ser vazio se não houver contas):
```json
[]
```

---

## 📊 LOGS EM TEMPO REAL

A aplicação mostrará logs detalhados no console:

```
2026-04-24 14:35:20 - seubanco.banco.controller.ContaController - Requisição GET: listar todas as contas
2026-04-24 14:35:20 - seubanco.banco.service.ContaService - Listando todas as contas
2026-04-24 14:35:20 - seubanco.banco.service.ContaService - Total de contas encontradas: 0
```

---

## 🛑 PARAR A APLICAÇÃO

- **Windows:** `Ctrl + C` no terminal
- **Limpar:** `.\mvnw.cmd clean`

---

## 🔧 CONFIGURAÇÕES

### Porta (padrão: 8082)
Edite em: `src/main/resources/application.properties`
```properties
server.port=8082
```

### Database
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/banco_java
spring.datasource.username=root
spring.datasource.password=admin
```

### Logs
```properties
logging.level.seubanco.banco=DEBUG
logging.pattern.console=%d{yyyy-MM-dd HH:mm:ss} - %logger{36} - %msg%n
```

---

## 🚨 ERROS COMUNS

### ❌ "Could not get JDBC Connection"
**Causa:** MySQL não está rodando
**Solução:** Inicie o MySQL
```bash
# Windows
net start MySQL80
```

### ❌ "Unknown database 'banco_java'"
**Causa:** Banco de dados não existe
**Solução:** Crie o banco
```sql
CREATE DATABASE banco_java;
```

### ❌ "Access denied for user 'root'@'localhost'"
**Causa:** Credenciais incorretas
**Solução:** Verifique em `application.properties`
```properties
spring.datasource.username=root
spring.datasource.password=admin
```

---

## 📚 DOCUMENTAÇÃO

Vimos criados esses arquivos de ajuda:

1. **API_EXEMPLOS.md** - Documentação completa dos endpoints
2. **ALTERACOES_TITULAR.md** - Detalhes das mudanças
3. **TESTES_PRATICOS.md** - Exemplos de requisições
4. **GUIA_INICIALIZACAO.md** - Este arquivo (instruções de execução)

---

## 🎯 PRÓXIMO PASSO

Execute:
```bash
.\mvnw.cmd spring-boot:run
```

Depois teste com:
```bash
curl -X POST http://localhost:8082/contas \
  -H "Content-Type: application/json" \
  -d '{"titular":"João Silva","saldo":1000,"tipo":"CORRENTE"}'
```

---

## ✨ RESUMO DAS NOVIDADES

✅ Campo `titular` adicionado e validado
✅ Logs detalhados em todos os endpoints
✅ Erro handling robusto
✅ Documentação completa
✅ Exemplos práticos de uso
✅ Pronto para conectar com Frontend

Boa sorte! 🚀


