# 🧪 EXEMPLOS PRÁTICOS - TESTE A API

## 1️⃣ CRIAR CONTA COM TITULAR

### cURL:
```bash
curl -X POST http://localhost:8082/contas \
  -H "Content-Type: application/json" \
  -d '{
    "titular": "João Silva",
    "saldo": 1000.00,
    "tipo": "CORRENTE"
  }'
```

### Resultado Esperado:
```json
{
  "numero": 1,
  "titular": "João Silva",
  "saldo": 1000.0,
  "tipo": "CORRENTE"
}
```

---

## 2️⃣ CRIAR OUTRA CONTA

### cURL:
```bash
curl -X POST http://localhost:8082/contas \
  -H "Content-Type: application/json" \
  -d '{
    "titular": "Maria Santos",
    "saldo": 5000.00,
    "tipo": "POUPANCA"
  }'
```

### Resultado:
```json
{
  "numero": 2,
  "titular": "Maria Santos",
  "saldo": 5000.0,
  "tipo": "POUPANCA"
}
```

---

## 3️⃣ LISTAR TODAS AS CONTAS

### cURL:
```bash
curl -X GET http://localhost:8082/contas
```

### Resultado:
```json
[
  {
    "numero": 1,
    "titular": "João Silva",
    "saldo": 1000.0,
    "tipo": "CORRENTE"
  },
  {
    "numero": 2,
    "titular": "Maria Santos",
    "saldo": 5000.0,
    "tipo": "POUPANCA"
  }
]
```

---

## 4️⃣ FAZER DEPÓSITO

### cURL:
```bash
curl -X PUT "http://localhost:8082/contas/1/depositar?valor=500"
```

### Resultado:
```json
{
  "numero": 1,
  "titular": "João Silva",
  "saldo": 1500.0,
  "tipo": "CORRENTE"
}
```

---

## 5️⃣ FAZER SAQUE

### cURL:
```bash
curl -X PUT "http://localhost:8082/contas/1/sacar?valor=200"
```

### Resultado:
```json
{
  "numero": 1,
  "titular": "João Silva",
  "saldo": 1300.0,
  "tipo": "CORRENTE"
}
```

---

## 6️⃣ TESTE DE ERRO - CONTA NÃO ENCONTRADA

### cURL:
```bash
curl -X PUT "http://localhost:8082/contas/999/depositar?valor=100"
```

### Resultado (Erro 404):
```json
{
  "status": 404,
  "erro": "Conta não encontrada com id: 999",
  "caminho": "/contas/999/depositar",
  "timestamp": "2026-04-24T13:45:30.123456"
}
```

---

## 7️⃣ TESTE DE ERRO - SALDO INSUFICIENTE

### cURL:
```bash
curl -X PUT "http://localhost:8082/contas/1/sacar?valor=10000"
```

### Resultado (Erro 400):
```json
{
  "status": 400,
  "erro": "Saldo insuficiente",
  "caminho": "/contas/1/sacar",
  "timestamp": "2026-04-24T13:45:35.654321"
}
```

---

## 8️⃣ TESTE DE ERRO - CRIAR SEM TITULAR

### cURL:
```bash
curl -X POST http://localhost:8082/contas \
  -H "Content-Type: application/json" \
  -d '{
    "saldo": 1000.00,
    "tipo": "CORRENTE"
  }'
```

### Resultado (Erro 400):
```json
{
  "status": 400,
  "erro": "Titular não pode ser vazio",
  "caminho": "/contas",
  "timestamp": "2026-04-24T13:45:40.789012"
}
```

---

## 9️⃣ TESTE DE ERRO - SALDO NEGATIVO

### cURL:
```bash
curl -X POST http://localhost:8082/contas \
  -H "Content-Type: application/json" \
  -d '{
    "titular": "Pedro Costa",
    "saldo": -500.00,
    "tipo": "CORRENTE"
  }'
```

### Resultado (Erro 400):
```json
{
  "status": 400,
  "erro": "Saldo inicial não pode ser negativo",
  "caminho": "/contas",
  "timestamp": "2026-04-24T13:45:45.234567"
}
```

---

## 🔟 DELETAR CONTA

### cURL:
```bash
curl -X DELETE http://localhost:8082/contas/1
```

### Resultado:
```
(HTTP 204 - Sem conteúdo)
```

---

## 📱 USANDO POSTMAN

### 1. Criar nova Requisição POST
- **URL:** `http://localhost:8082/contas`
- **Method:** POST
- **Headers:** 
  ```
  Content-Type: application/json
  ```
- **Body (raw JSON):**
  ```json
  {
    "titular": "João Silva",
    "saldo": 1000.00,
    "tipo": "CORRENTE"
  }
  ```

### 2. Fazer Depósito
- **URL:** `http://localhost:8082/contas/1/depositar?valor=500`
- **Method:** PUT
- **Click Send**

### 3. Fazer Saque
- **URL:** `http://localhost:8082/contas/1/sacar?valor=200`
- **Method:** PUT
- **Click Send**

### 4. Listar Todas
- **URL:** `http://localhost:8082/contas`
- **Method:** GET
- **Click Send**

---

## 🔍 VERIFICAR LOGS

A aplicação registra tudo! Verifique a saída do console:

```
2026-04-24 13:45:30 - seubanco.banco.controller.ContaController - Requisição POST: criar nova conta do tipo CORRENTE para titular João Silva
2026-04-24 13:45:30 - seubanco.banco.service.ContaService - Criando nova conta com tipo: CORRENTE e titular: João Silva
2026-04-24 13:45:30 - seubanco.banco.service.ContaService - Conta criada com sucesso. ID: 1, Titular: João Silva, Saldo inicial: R$ 1000.0
```

---

## 🎯 CHECKLIST DE TESTES

- [ ] Criar conta com titular válido
- [ ] Criar conta sem titular (deve falhar)
- [ ] Criar conta com saldo negativo (deve falhar)
- [ ] Listar todas as contas
- [ ] Depositar na conta
- [ ] Sacar da conta
- [ ] Sacar mais que o saldo (deve falhar)
- [ ] Acessar conta inexistente (deve falhar)
- [ ] Deletar conta


