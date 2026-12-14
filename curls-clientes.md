### cURL para endpoints de Clientes

Base URL padrão: `http://localhost:8080/api/clientes`

Você pode ajustar o host/porta conforme necessário.

#### Variável de base (opcional)

```bash
# Bash / Linux / macOS
BASE_URL="http://localhost:8080/api/clientes"
```

```powershell
# Windows PowerShell
$BASE_URL = "http://localhost:8080/api/clientes"
```

---

### 1) Criar cliente (POST /api/clientes)
Payload esperado: `nome`, `email`, `telefone`, `cpf`.

```bash
curl -X POST "$BASE_URL" \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Maria Silva",
    "email": "maria.silva@example.com",
    "telefone": "+55 11 91234-5678",
    "cpf": "12345678901"
  }'
```

```powershell
curl -Method POST $BASE_URL `
  -Headers @{"Content-Type"="application/json"} `
  -Body '{
    "nome": "Maria Silva",
    "email": "maria.silva@example.com",
    "telefone": "+55 11 91234-5678",
    "cpf": "12345678901"
  }'
```

Resposta esperada: 201 Created com JSON do cliente (inclui `id` e `ativo`).

---

### 2) Buscar cliente por ID (GET /api/clientes/{id})
Substitua `{id}` por um UUID válido retornado na criação.

```bash
CLIENTE_ID="00000000-0000-0000-0000-000000000000"  # exemplo
curl -X GET "$BASE_URL/$CLIENTE_ID" -H "Accept: application/json"
```

```powershell
$CLIENTE_ID = "00000000-0000-0000-0000-000000000000"  # exemplo
curl -Method GET "$BASE_URL/$CLIENTE_ID" -Headers @{"Accept"="application/json"}
```

Resposta esperada: 200 OK com JSON do cliente.

---

### 3) Listar clientes (GET /api/clientes)

```bash
curl -X GET "$BASE_URL" -H "Accept: application/json"
```

```powershell
curl -Method GET $BASE_URL -Headers @{"Accept"="application/json"}
```

Resposta esperada: 200 OK com array de clientes.

---

### 4) Atualizar cliente (PUT /api/clientes/{id})
Mesmo payload de criação.

```bash
CLIENTE_ID="00000000-0000-0000-0000-000000000000"  # exemplo
curl -X PUT "$BASE_URL/$CLIENTE_ID" \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Maria S. Atualizada",
    "email": "maria.atualizada@example.com",
    "telefone": "+55 11 99876-5432",
    "cpf": "12345678901"
  }'
```

```powershell
$CLIENTE_ID = "00000000-0000-0000-0000-000000000000"  # exemplo
curl -Method PUT "$BASE_URL/$CLIENTE_ID" `
  -Headers @{"Content-Type"="application/json"} `
  -Body '{
    "nome": "Maria S. Atualizada",
    "email": "maria.atualizada@example.com",
    "telefone": "+55 11 99876-5432",
    "cpf": "12345678901"
  }'
```

Resposta esperada: 200 OK com JSON atualizado.

---

### 5) Deletar cliente (DELETE /api/clientes/{id})

```bash
CLIENTE_ID="00000000-0000-0000-000000000000"  # exemplo
curl -X DELETE "$BASE_URL/$CLIENTE_ID"
```

```powershell
$CLIENTE_ID = "00000000-0000-0000-000000000000"  # exemplo
curl -Method DELETE "$BASE_URL/$CLIENTE_ID"
```

Resposta esperada: 204 No Content.

---

### Observações
- Em ambiente padrão, a aplicação usa o profile `dev` e porta 8080. Ajuste `BASE_URL` se a porta/host for diferente.
- Erros de regra de negócio retornam 400 (Bad Request) com mensagem (tratados por `DomainException`).
