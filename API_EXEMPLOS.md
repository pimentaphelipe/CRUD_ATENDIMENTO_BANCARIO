# 📱 DOCUMENTAÇÃO DA API BANCO

## Campo Titular Adicionado! ✅

Agora as contas possuem um campo **`titular`** que armazena o nome do dono da conta.

---

## 🔗 BASE URL
```
http://localhost:8082
```

---

## 📋 ENDPOINTS

### 1️⃣ LISTAR TODAS AS CONTAS
```http
GET /contas
```

**Response (200 OK):**
```json
[
  {
    "numero": 1,
    "titular": "João Silva",
    "saldo": 1500.00,
    "tipo": "CORRENTE"
  },
  {
    "numero": 2,
    "titular": "Maria Santos",
    "saldo": 2500.00,
    "tipo": "POUPANCA"
  }
]
```

---

### 2️⃣ CRIAR NOVA CONTA
```http
POST /contas
Content-Type: application/json
```

**Request Body:**
```json
{
  "titular": "João Silva",
  "saldo": 1000.00,
  "tipo": "CORRENTE"
}
```

**Response (200 OK):**
```json
{
  "numero": 1,
  "titular": "João Silva",
  "saldo": 1000.00,
  "tipo": "CORRENTE"
}
```

**Validações:**
- ❌ `titular` **obrigatório** e não pode ser vazio
- ❌ `saldo` não pode ser negativo
- ✅ `tipo` pode ser: `CORRENTE` ou `POUPANCA`

---

### 3️⃣ BUSCAR CONTA POR ID
```http
GET /contas/{id}
```

**Exemplo:**
```
GET /contas/1
```

**Response (200 OK):**
```json
{
  "numero": 1,
  "titular": "João Silva",
  "saldo": 1500.00,
  "tipo": "CORRENTE"
}
```

**Erro (404 Not Found):**
```json
{
  "status": 404,
  "erro": "Conta não encontrada com id: 999",
  "caminho": "/contas/999",
  "timestamp": "2026-04-24T12:30:45"
}
```

---

### 4️⃣ DEPOSITAR NA CONTA
```http
PUT /contas/{id}/depositar?valor=500.00
```

**Exemplo:**
```
PUT /contas/1/depositar?valor=500.00
```

**Response (200 OK):**
```json
{
  "numero": 1,
  "titular": "João Silva",
  "saldo": 1500.00,
  "tipo": "CORRENTE"
}
```

**Validações:**
- ❌ Valor deve ser maior que zero
- ❌ Conta deve existir

**Erro (400 Bad Request):**
```json
{
  "status": 400,
  "erro": "Valor de depósito deve ser maior que zero",
  "caminho": "/contas/1/depositar",
  "timestamp": "2026-04-24T12:30:45"
}
```

---

### 5️⃣ SACAR DA CONTA
```http
PUT /contas/{id}/sacar?valor=200.00
```

**Exemplo:**
```
PUT /contas/1/sacar?valor=200.00
```

**Response (200 OK):**
```json
{
  "numero": 1,
  "titular": "João Silva",
  "saldo": 1300.00,
  "tipo": "CORRENTE"
}
```

**Validações:**
- ❌ Valor deve ser maior que zero
- ❌ Saldo deve ser suficiente
- ❌ Conta deve existir

**Erro (400 Bad Request):**
```json
{
  "status": 400,
  "erro": "Saldo insuficiente",
  "caminho": "/contas/1/sacar",
  "timestamp": "2026-04-24T12:30:45"
}
```

---

### 6️⃣ DELETAR CONTA
```http
DELETE /contas/{id}
```

**Exemplo:**
```
DELETE /contas/1
```

**Response (204 No Content)** ✅

**Erro (404 Not Found):**
```json
{
  "status": 404,
  "erro": "Conta não encontrada com id: 999",
  "caminho": "/contas/1",
  "timestamp": "2026-04-24T12:30:45"
}
```

---

## 🧪 EXEMPLOS COM CURL

### Criar Conta
```bash
curl -X POST http://localhost:8082/contas \
  -H "Content-Type: application/json" \
  -d '{
    "titular": "João Silva",
    "saldo": 1000.00,
    "tipo": "CORRENTE"
  }'
```

### Listar Todas
```bash
curl -X GET http://localhost:8082/contas
```

### Depositar
```bash
curl -X PUT "http://localhost:8082/contas/1/depositar?valor=500.00"
```

### Sacar
```bash
curl -X PUT "http://localhost:8082/contas/1/sacar?valor=200.00"
```

### Deletar
```bash
curl -X DELETE http://localhost:8082/contas/1
```

---

## 📊 ESTRUTURA DO JSON CONTA

```json
{
  "numero": 1,           // ID gerado automaticamente
  "titular": "String",   // ✨ NOVO! Nome do titular
  "saldo": 1000.00,      // Saldo atual da conta
  "tipo": "CORRENTE"     // CORRENTE ou POUPANCA
}
```

---

## 🔔 CAMPOS OBRIGATÓRIOS AO CRIAR CONTA

| Campo | Tipo | Obrigatório | Validação |
|-------|------|------------|-----------|
| `numero` | Long | ❌ | Auto-gerado |
| `titular` | String | ✅ | Não vazio |
| `saldo` | Double | ✅ | >= 0 |
| `tipo` | Enum | ✅ | CORRENTE ou POUPANCA |

---

## 🔐 CÓDIGOS DE RESPOSTA

| Código | Significado | Descrição |
|--------|------------|-----------|
| 200 | OK | Requisição bem-sucedida |
| 204 | No Content | Deletado com sucesso |
| 400 | Bad Request | Erro de validação |
| 404 | Not Found | Conta não encontrada |

---

## 📝 LOGS

Todos os endpoints têm logs detalhados:
- ✅ Requisições recebidas
- ✅ Operações realizadas
- ✅ Erros ocorridos
- ✅ Timestamps de tudo

**Verifique em:** `src/main/resources/application.properties`

---

## 🚀 PRÓXIMAS ETAPAS

1. Iniciar a aplicação: `.\mvnw.cmd spring-boot:run`
2. Testar endpoints com POSTMAN, curl ou seu Frontend
3. Verificar logs em tempo real
4. Integrar com seu Frontend


