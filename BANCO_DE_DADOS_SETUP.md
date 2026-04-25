# 💾 GUIA PRÁTICO - BANCO DE DADOS

## ⚡ RESUMO RÁPIDO

```
1. Abrir MySQL
2. Executar 1 comando
3. Pronto! ✅ (A tabela é criada automaticamente)
```

---

## 📋 PASSO 1: VERIFICAR SE MYSQL ESTÁ RODANDO

### Windows - Verificar MySQL

**Opção 1: XAMPP (mais comum)**
1. Abrir XAMPP Control Panel
2. Clicar em **"Start"** ao lado de MySQL
3. Verá: "MySQL running on port 3306"

**Opção 2: Verificar direto**
```bash
netstat -ano | findstr :3306
```
Se retornar algo, MySQL está rodando ✅

**Opção 3: Testar conexão**
```bash
mysql -u root -p
```
Digitar senha (padrão é vazio, só pressionar Enter)

---

## 📊 PASSO 2: CRIAR BANCO DE DADOS

### Abrir MySQL Command Line

**Opção 1: Via XAMPP**
1. Abrir XAMPP Control Panel
2. Clicar em "Shell" (canto inferior)

**Opção 2: Via CMD Direto**
```bash
mysql -u root -p
```
Pressionar Enter (sem senha, ou digitare a senha se tiver)

---

## 💾 PASSO 3: EXECUTAR O COMANDO

Após estar no MySQL, execute:

```sql
CREATE DATABASE banco_java;
```

### Resultado esperado:
```
Query OK, 1 row affected (0.02 sec)
```

✅ **Banco criado com sucesso!**

---

## ✅ PASSO 4: VERIFICAR SE FOI CRIADO

```sql
SHOW DATABASES;
```

Você verá algo como:
```
+--------------------+
| Database           |
+--------------------+
| information_schema |
| mysql              |
| performance_schema |
| banco_java         | ← ✅ AQUI!
+--------------------+
```

---

## 🔧 PASSO 5: PRONTO! DEIXE O HIBERNATE FAZER O RESTO

**Feche o MySQL:**
```sql
exit;
```

Agora quando você rodar a aplicação:

```bash
.\mvnw.cmd spring-boot:run
```

O **Hibernate** criará AUTOMATICAMENTE:
- ✅ Tabela `conta`
- ✅ Coluna `numero` (ID auto-incremento)
- ✅ Coluna `titular` (String)
- ✅ Coluna `saldo` (Decimal)
- ✅ Coluna `tipo` (String)

---

## 🎯 RESULTADO FINAL

Após a aplicação rodar, vire será criada a tabela:

```sql
-- Verifique com:
USE banco_java;
SHOW TABLES;

-- Resultado:
+---------------------+
| Tables_in_banco_java |
+---------------------+
| conta               | ← ✅ Criada automaticamente!
+---------------------+

-- Verifique a estrutura:
DESCRIBE conta;

-- Resultado:
+--------+---------+------+-----+---------+----------------+
| Field  | Type    | Null | Key | Default | Extra          |
+--------+---------+------+-----+---------+----------------+
| numero | bigint  | NO   | PRI | NULL    | auto_increment |
| saldo  | double  | YES  |     | NULL    |                |
| tipo   | varchar | YES  |     | NULL    |                |
| titular| varchar | YES  |     | NULL    |                |
+--------+---------+------+-----+---------+----------------+
```

---

## 📝 SCRIPT COMPLETO (Copie e Cole)

Se preferir fazer tudo de uma vez:

```bash
# 1. Abrir MySQL
mysql -u root -p

# 2. No prompt do MySQL, digitar:
CREATE DATABASE banco_java;
```

**Pronto!** 🎉

---

## 🚨 ERROS COMUNS

### ❌ "Can't connect to MySQL server"

**Causa:** MySQL não está rodando

**Solução:**
```bash
# Iniciar MySQL (Windows)
net start MySQL80

# Ou via XAMPP
# Clique em "Start" ao lado de MySQL no XAMPP Control Panel
```

### ❌ "Access denied for user 'root'@'localhost'"

**Causa:** Senha incorreta

**Solução:**
```bash
# Tente com senha vazia (padrão)
mysql -u root -p
# Só pressione Enter quando pedir senha

# Ou com senha específica
mysql -u root -p sua_senha
```

### ❌ "Database 'banco_java' already exists"

**Causa:** Banco já existe

**Solução:**
```sql
-- Deletar e criar novamente
DROP DATABASE banco_java;
CREATE DATABASE banco_java;

-- Ou apenas usar o que já existe
USE banco_java;
```

---

## ✨ VERIFICAÇÃO FINAL

Após rodar a aplicação (`.\mvnw.cmd spring-boot:run`), console mostrará:

```
...
Hibernate: create table conta (numero bigint not null auto_increment, ...
...
Started BancoApplication in X seconds
```

✅ **Tabela criada automaticamente!**

Agora você pode:
```bash
USE banco_java;
SELECT * FROM conta;  -- Vazio no início
```

---

## 🎯 CONCLUSÃO

Você SÓ precisa fazer:

```sql
CREATE DATABASE banco_java;
```

**Tudo o mais é automático!** ✅

A aplicação Spring Boot + Hibernate:
✅ Cria a tabela automaticamente
✅ Cria as colunas corretas
✅ Configura os tipos de dados
✅ Tudo funciona!

---

## 📋 CHECKLIST BANCO DE DADOS

- [ ] MySQL instalado e rodando
- [ ] Comando executado: `CREATE DATABASE banco_java;`
- [ ] Banco criado com sucesso
- [ ] Aplicação iniciada: `.\mvnw.cmd spring-boot:run`
- [ ] Tabela `conta` criada automaticamente
- [ ] Acesse: `http://localhost:8082`
- [ ] Teste endpoint: `http://localhost:8082/contas`
- [ ] Crie uma conta via Frontend
- [ ] Verifique no banco: `SELECT * FROM conta;`

**TUDO PRONTO!** 🎉


