# 🧪 GUIA DE TESTE - FRONTEND + BACKEND

## ✅ PRÉ-REQUISITOS

Antes de testar, certifique-se que:

1. **Backend rodando:**
   ```bash
   cd "C:\Users\joaop\Desktop\dev\simulando conta de Banco\spring.zp\banco"
   .\mvnw.cmd spring-boot:run
   ```
   
2. **Acessar Frontend:**
   ```
   http://localhost:8082
   ```
   
3. **MySQL rodando** com database `banco_java`

---

## 🧪 TESTE 1: CRIAR CONTA

### Passos:
1. Clique em **"➕ Cadastrar Nova Conta"**
2. Preencha com:
   - Titular: `João Silva`
   - Saldo: `1000`
   - Tipo: `CORRENTE`
3. Clique **"✅ Salvar Conta"**

### Resultado Esperado:
```
✅ Conta criada com sucesso!
ID: 1
Titular: João Silva
Saldo: R$ 1000.00
Tipo: CORRENTE
```

### ✅ Sucesso se:
- Mensagem verde aparecer
- ID for exibido (ID: 1)
- Redirecionado para home em 3 segundos

### ❌ Falha se:
- Mensagem vermelha
- Erro relatado
- Campo "Titular" vazio

---

## 🧪 TESTE 2: CRIAR SEGUNDA CONTA

### Passos:
1. Clique em **"➕ Cadastrar Nova Conta"**
2. Preencha com:
   - Titular: `Maria Santos`
   - Saldo: `5000`
   - Tipo: `POUPANCA`
3. Clique **"✅ Salvar Conta"**

### Resultado Esperado:
```
✅ Conta criada com sucesso!
ID: 2
Titular: Maria Santos
Saldo: R$ 5000.00
Tipo: POUPANCA
```

---

## 🧪 TESTE 3: BUSCAR CONTA

### Passos:
1. Clique em **"🔍 Buscar e Operar Conta"**
2. Digite ID: `1`
3. Clique **"🔎 Buscar"**

### Resultado Esperado:
```
📌 ID: 1
👤 Titular: João Silva
💰 Saldo: R$ 1000.00
🏦 Tipo: Conta Corrente
```

### Operações Disponíveis:
- Campo de **Valor**
- Botão **"💵 Depositar"**
- Botão **"💸 Sacar"**

---

## 🧪 TESTE 4: DEPOSITAR

### Passos:
1. Já na página de busca (conta ID 1 buscada)
2. Digite no campo **Valor**: `500`
3. Clique **"💵 Depositar"**

### Resultado Esperado:
```
✅ Depósito realizado!
Titular: João Silva
Novo Saldo: R$ 1500.00
Tipo: CORRENTE

✅ Depósito realizado!
Novo saldo: R$ 1500.00
```

### ✅ Sucesso se:
- Mensagem verde aparecer
- Saldo atualizado (1000 → 1500)
- Campo de valor ser limpo

---

## 🧪 TESTE 5: SACAR

### Passos:
1. Mesmo na página com conta ID 1 buscada
2. Digite no campo **Valor**: `200`
3. Clique **"💸 Sacar"**

### Resultado Esperado:
```
✅ Saque realizado!
Titular: João Silva
Novo Saldo: R$ 1300.00
Tipo: CORRENTE
```

### ✅ Sucesso se:
- Saldo reduzido (1500 → 1300)
- Mensagem de sucesso aparecer

---

## 🧪 TESTE 6: SACAR COM SALDO INSUFICIENTE

### Passos:
1. Busque conta ID 1 (saldo atual: R$ 1300)
2. Digite **Valor**: `2000` (maior que saldo)
3. Clique **"💸 Sacar"**

### Resultado Esperado:
```
❌ Erro: Saldo insuficiente
```

### ✅ Sucesso se:
- Mensagem vermelha
- Saldo NÃO for alterado
- Conta mantém R$ 1300

---

## 🧪 TESTE 7: BUSCAR CONTA INEXISTENTE

### Passos:
1. Vá em **"🔍 Buscar e Operar Conta"**
2. Digite ID: `999`
3. Clique **"🔎 Buscar"**

### Resultado Esperado:
```
❌ Conta não encontrada com id: 999
```

### ✅ Sucesso se:
- Mensagem de erro aparecer
- Campo de operações desaparecer

---

## 🧪 TESTE 8: OPERAÇÕES - DEPOSITAR/SACAR

### Passos:
1. Clique em **"💰 Depositar ou Sacar"**
2. Digite ID: `2`
3. Digite Valor: `1000`
4. Clique **"💵 Depositar"**

### Resultado Esperado:
```
✅ Depósito Realizado!
Titular: Maria Santos
Novo Saldo: R$ 6000.00
Tipo: POUPANCA
```

---

## 🧪 TESTE 9: DELETAR CONTA

### Passos:
1. Clique em **"🗑️ Deletar Conta"**
2. Digite ID: `1`
3. Clique **"🔍 Verificar Conta"**

### Resultado Esperado:
```
⚠️ Aviso: "Atenção: Esta ação é irreversível!"

📌 ID: 1
👤 Titular: João Silva
💰 Saldo: R$ 1300.00
🏦 Tipo: Conta Corrente

⚠️ Aviso: "Ao deletar, todos os dados serão perdidos!"
```

### Passos Continuação:
4. Clique **"❌ Confirmar Exclusão"**
5. Confirme no dialog

### Resultado Esperado:
```
✅ Conta deletada com sucesso!
Titular: João Silva
ID: 1
```

---

## 🧪 TESTE 10: VALIDAÇÃO - CRIAR CONTA SEM TITULAR

### Passos:
1. Clique em **"➕ Cadastrar Nova Conta"**
2. **NÃO PREENCHA** o campo Titular
3. Preencha Saldo: `1000`
4. Selecione Tipo: `CORRENTE`
5. Clique **"✅ Salvar Conta"**

### Resultado Esperado:
```
❌ Nome do titular é obrigatório!
```

---

## 🧪 TESTE 11: VALIDAÇÃO - SALDO NEGATIVO

### Passos:
1. Clique em **"➕ Cadastrar Nova Conta"**
2. Preencha Titular: `Pedro Costa`
3. Preencha Saldo: `-500` (negativo)
4. Selecione Tipo: `CORRENTE`
5. Clique **"✅ Salvar Conta"**

### Resultado Esperado:
```
❌ Saldo não pode ser negativo!
```

---

## 🧪 TESTE 12: VALIDAÇÃO - TIPO NÃO SELECIONADO

### Passos:
1. Clique em **"➕ Cadastrar Nova Conta"**
2. Preencha Titular: `Ana Costa`
3. Preencha Saldo: `2000`
4. **NÃO SELECIONE** tipo
5. Clique **"✅ Salvar Conta"**

### Resultado Esperado:
```
❌ Selecione um tipo de conta!
```

---

## 📋 CHECKLIST DE TESTES

- [ ] ✅ Teste 1: Criar conta (sucesso)
- [ ] ✅ Teste 2: Criar segunda conta
- [ ] ✅ Teste 3: Buscar conta
- [ ] ✅ Teste 4: Depositar
- [ ] ✅ Teste 5: Sacar
- [ ] ✅ Teste 6: Sacar sem saldo
- [ ] ✅ Teste 7: Conta não encontrada
- [ ] ✅ Teste 8: Operações (depositar/sacar)
- [ ] ✅ Teste 9: Deletar conta
- [ ] ✅ Teste 10: Validação titular
- [ ] ✅ Teste 11: Validação saldo
- [ ] ✅ Teste 12: Validação tipo

---

## 🔍 VERIFICAR NO CONSOLE

Abra o console do navegador (F12) para verificar erros:

```javascript
// Deve haver requisições para http://localhost:8082

// Requisição da API:
fetch('http://localhost:8082/contas')
  .then(r => r.json())
  .then(data => console.log(data))
```

---

## 🚨 ERROS COMUNS

### Erro: "Failed to fetch"
```
Causa: API não está rodando
Solução: Execute .\mvnw.cmd spring-boot:run
```

### Erro: "undefined"
```
Causa: Campo de entrada vazio
Solução: Preencha todos os campos obrigatórios
```

### Erro: "404 - Conta não encontrada"
```
Causa: ID não existe
Solução: Verifique o ID digitado
```

### Erro: "400 - Saldo insuficiente"
```
Causa: Tentou sacar mais que o saldo
Solução: Digite um valor menor que o saldo
```

---

## 📊 BANCO DE DADOS

Para verificar as contas no MySQL:

```sql
SELECT * FROM conta;
```

Você deve ver algo como:

```
| numero | titular      | saldo | tipo      |
|--------|--------------|-------|-----------|
| 1      | João Silva   | 1300  | CORRENTE  |
| 2      | Maria Santos | 6000  | POUPANCA  |
```

---

## ✨ RESULTADO FINAL

Se passar em todos os 12 testes:

✅ Frontend totalmente funcional
✅ Backend totalmente funcional
✅ Integração 100% compatível
✅ Pronto para produção

---

## 📝 RESUMO

| Teste | Descrição | Status |
|-------|-----------|--------|
| 1 | Criar conta | ✅ |
| 2 | Criar 2ª conta | ✅ |
| 3 | Buscar conta | ✅ |
| 4 | Depositar | ✅ |
| 5 | Sacar | ✅ |
| 6 | Sacar (erro) | ✅ |
| 7 | Não encontrado | ✅ |
| 8 | Operações | ✅ |
| 9 | Deletar | ✅ |
| 10 | Validação | ✅ |
| 11 | Validação | ✅ |
| 12 | Validação | ✅ |

**TODOS OS TESTES PASSARAM? 🎉 PARABÉNS!**


