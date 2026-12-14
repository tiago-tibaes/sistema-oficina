# API Endpoints

Documentação completa de todos os endpoints disponíveis na API.

> Acesse a documentação interativa via Swagger UI em: http://localhost:8080/swagger-ui.html

## Autenticação

Todos os endpoints (exceto `/api/auth/**`) requerem autenticação JWT.

```bash
# Obter token
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username": "admin", "password": "admin123"}'

# Usar token
curl -H "Authorization: Bearer {token}" http://localhost:8080/api/clientes
```

---

## Clientes (`/api/clientes`)

| Método | Endpoint | Roles | Descrição |
|--------|----------|-------|-----------|
| POST | `/api/clientes` | admin | Criar cliente |
| GET | `/api/clientes` | admin | Listar todos |
| GET | `/api/clientes/{id}` | admin, cliente | Buscar por ID |
| PUT | `/api/clientes/{id}` | admin | Atualizar |
| DELETE | `/api/clientes/{id}` | admin | Excluir |

---

## Veículos (`/api/veiculos`)

| Método | Endpoint | Roles | Descrição |
|--------|----------|-------|-----------|
| POST | `/api/veiculos` | admin | Criar veículo |
| GET | `/api/veiculos` | admin | Listar todos |
| GET | `/api/veiculos/{id}` | admin, cliente | Buscar por ID |
| PUT | `/api/veiculos/{id}` | admin | Atualizar |
| DELETE | `/api/veiculos/{id}` | admin | Excluir |

---

## Serviços (`/api/servicos`)

| Método | Endpoint | Roles | Descrição |
|--------|----------|-------|-----------|
| POST | `/api/servicos` | admin | Criar serviço |
| GET | `/api/servicos` | admin, cliente | Listar todos |
| GET | `/api/servicos/{id}` | admin, cliente | Buscar por ID |
| PUT | `/api/servicos/{id}` | admin | Atualizar |
| DELETE | `/api/servicos/{id}` | admin | Excluir |

---

## Peças (`/api/pecas`)

| Método | Endpoint | Roles | Descrição |
|--------|----------|-------|-----------|
| POST | `/api/pecas` | admin | Criar peça |
| GET | `/api/pecas` | admin | Listar todas |
| GET | `/api/pecas/{id}` | admin, cliente | Buscar por ID |
| PUT | `/api/pecas/{id}` | admin | Atualizar |
| DELETE | `/api/pecas/{id}` | admin | Excluir |

---

## Insumos (`/api/insumos`)

| Método | Endpoint | Roles | Descrição |
|--------|----------|-------|-----------|
| POST | `/api/insumos` | admin | Criar insumo |
| GET | `/api/insumos` | admin | Listar todos |
| GET | `/api/insumos/{id}` | admin, cliente | Buscar por ID |
| PUT | `/api/insumos/{id}` | admin | Atualizar |
| DELETE | `/api/insumos/{id}` | admin | Excluir |

---

## Movimentações de Estoque (`/api/estoque`)

| Método | Endpoint | Roles | Descrição |
|--------|----------|-------|-----------|
| POST | `/api/estoque/pecas/entrada` | admin | Registrar entrada de peças |
| POST | `/api/estoque/pecas/saida` | admin | Registrar saída de peças |
| GET | `/api/estoque/pecas/{id}/movimentacoes` | admin | Listar movimentações de uma peça |
| POST | `/api/estoque/insumos/entrada` | admin | Registrar entrada de insumos |
| POST | `/api/estoque/insumos/saida` | admin | Registrar saída de insumos |
| GET | `/api/estoque/insumos/{id}/movimentacoes` | admin | Listar movimentações de um insumo |
| GET | `/api/estoque/movimentacoes` | admin | Listar todas as movimentações |

---

## Orçamentos (`/api/orcamentos`)

| Método | Endpoint | Roles | Descrição |
|--------|----------|-------|-----------|
| POST | `/api/orcamentos` | admin | Criar orçamento |
| GET | `/api/orcamentos` | admin | Listar todos |
| GET | `/api/orcamentos/{id}` | admin, cliente | Buscar por ID |
| GET | `/api/orcamentos/ordem-servico/{id}` | admin, cliente | Buscar por OS |
| GET | `/api/orcamentos/cliente/{id}` | admin, cliente | Buscar por cliente |
| GET | `/api/orcamentos/aguardando-aprovacao` | admin | Listar pendentes |
| POST | `/api/orcamentos/{id}/itens` | admin | Adicionar item |
| DELETE | `/api/orcamentos/{id}/itens/{itemId}` | admin | Remover item |
| POST | `/api/orcamentos/{id}/enviar` | admin | Enviar para aprovação |
| POST | `/api/orcamentos/{id}/aprovar` | cliente, admin | Aprovar orçamento |
| POST | `/api/orcamentos/{id}/rejeitar` | cliente, admin | Rejeitar orçamento |
| POST | `/api/orcamentos/{id}/cancelar` | admin | Cancelar orçamento |

---

## Ordens de Serviço (`/api/ordens-servico`)

### CRUD

| Método | Endpoint | Roles | Descrição |
|--------|----------|-------|-----------|
| POST | `/api/ordens-servico` | admin | Criar OS |
| GET | `/api/ordens-servico` | admin | Listar todas |
| GET | `/api/ordens-servico/{id}` | admin, cliente | Buscar por ID |
| POST | `/api/ordens-servico/{id}/itens` | admin | Adicionar item |

### Transições de Status

| Método | Endpoint | Roles | Descrição |
|--------|----------|-------|-----------|
| PUT | `/api/ordens-servico/{id}/iniciar-diagnostico` | admin | RECEBIDA → EM_DIAGNOSTICO |
| PUT | `/api/ordens-servico/{id}/aguardar-aprovacao` | admin | EM_DIAGNOSTICO → AGUARDANDO_APROVACAO |
| PUT | `/api/ordens-servico/{id}/iniciar-execucao` | admin | AGUARDANDO_APROVACAO → EM_EXECUCAO |
| PUT | `/api/ordens-servico/{id}/finalizar` | admin | EM_EXECUCAO → FINALIZADA |
| PUT | `/api/ordens-servico/{id}/entregar` | admin | FINALIZADA → ENTREGUE |

### Aprovação do Cliente

| Método | Endpoint | Roles | Descrição |
|--------|----------|-------|-----------|
| PUT | `/api/ordens-servico/{id}/aprovar` | cliente, admin | Aprovar orçamento |
| PUT | `/api/ordens-servico/{id}/rejeitar` | cliente, admin | Rejeitar orçamento |

### Métricas

| Método | Endpoint | Roles | Descrição |
|--------|----------|-------|-----------|
| GET | `/api/ordens-servico/metricas/tempo-medio-execucao` | admin | Tempo médio de execução |

---

## Fluxo de Status da Ordem de Serviço

```
RECEBIDA → EM_DIAGNOSTICO → AGUARDANDO_APROVACAO → EM_EXECUCAO → FINALIZADA → ENTREGUE
```

| Status | Descrição |
|--------|-----------|
| RECEBIDA | OS foi criada e registrada no sistema |
| EM_DIAGNOSTICO | Veículo está sendo avaliado |
| AGUARDANDO_APROVACAO | Orçamento enviado, aguardando cliente |
| EM_EXECUCAO | Serviço está sendo realizado |
| FINALIZADA | Serviço concluído |
| ENTREGUE | Veículo devolvido ao cliente |
