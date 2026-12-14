# Database Migrations

Este diretório contém as migrations do banco de dados usando Flyway.

## Ordem de Execução

| Versão | Arquivo | Descrição | Status |
|--------|---------|-----------|--------|
| V1 | `V1__create_clientes_table.sql` | Cria tabela `clientes` com campo `ativo` boolean | ✅ Existente |
| V2 | `V2__alter_clientes_add_timestamps.sql` | Altera tabela `clientes`: remove `ativo`, adiciona timestamps | ⚠️ Nova |
| V3 | `V3__create_veiculos_table.sql` | Cria tabela `veiculos` com timestamps | 🆕 Nova |

---

## V2: Alteração da Tabela Clientes

### Mudanças
- ❌ **Removido**: `ativo BOOLEAN`
- ✅ **Adicionado**:
  - `dt_criacao TIMESTAMP NOT NULL` - Data de criação
  - `dt_atualizacao TIMESTAMP` - Data da última atualização
  - `dt_exclusao TIMESTAMP` - Data de exclusão (soft delete)

### Migração de Dados
- Registros existentes recebem `dt_criacao = CURRENT_TIMESTAMP`
- Clientes com `ativo = FALSE` recebem `dt_exclusao = CURRENT_TIMESTAMP`
- Clientes com `ativo = TRUE` mantêm `dt_exclusao = NULL`

### Impacto
⚠️ **BREAKING CHANGE**: Aplicações que consultam diretamente o campo `ativo` precisarão ser atualizadas para usar `dt_exclusao IS NULL` como critério de cliente ativo.

---

## V3: Criação da Tabela Veículos

### Estrutura
```sql
CREATE TABLE veiculos (
    id UUID PRIMARY KEY,
    placa VARCHAR(7) NOT NULL UNIQUE,
    marca VARCHAR(100) NOT NULL,
    modelo VARCHAR(100) NOT NULL,
    ano INTEGER NOT NULL,
    dt_criacao TIMESTAMP NOT NULL,
    dt_atualizacao TIMESTAMP,
    dt_exclusao TIMESTAMP
);
```

### Constraints
- ✅ `ux_veiculos_placa`: Placa única (license plate uniqueness)
- ✅ `chk_veiculos_ano`: Ano entre 1900 e ano_atual + 1
- ✅ `ix_veiculos_dt_exclusao`: Índice para consultas de veículos ativos

### Soft Delete
Veículo está ativo quando `dt_exclusao IS NULL`

---

## Queries de Exemplo

### Listar apenas clientes ativos
```sql
SELECT * FROM clientes WHERE dt_exclusao IS NULL;
```

### Listar apenas veículos ativos
```sql
SELECT * FROM veiculos WHERE dt_exclusao IS NULL;
```

### Listar clientes excluídos nos últimos 30 dias
```sql
SELECT * FROM clientes
WHERE dt_exclusao IS NOT NULL
  AND dt_exclusao > CURRENT_TIMESTAMP - INTERVAL '30 days';
```

### Restaurar um cliente (soft delete reversal)
```sql
UPDATE clientes SET dt_exclusao = NULL WHERE id = 'uuid-aqui';
```

---

## Comandos Flyway

### Verificar status das migrations
```bash
./mvnw flyway:info
```

### Executar migrations pendentes
```bash
./mvnw flyway:migrate
```

### Validar migrations
```bash
./mvnw flyway:validate
```

### Limpar banco (⚠️ CUIDADO - apenas em desenvolvimento)
```bash
./mvnw flyway:clean
```

---

## Rollback (Manual)

⚠️ Flyway não suporta rollback automático. Se necessário reverter:

### Reverter V3 (drop veiculos)
```sql
DROP TABLE IF EXISTS veiculos CASCADE;
DELETE FROM flyway_schema_history WHERE version = '3';
```

### Reverter V2 (restaurar ativo)
```sql
-- Adicionar coluna ativo
ALTER TABLE clientes ADD COLUMN ativo BOOLEAN DEFAULT TRUE;

-- Migrar dt_exclusao de volta para ativo
UPDATE clientes SET ativo = FALSE WHERE dt_exclusao IS NOT NULL;
UPDATE clientes SET ativo = TRUE WHERE dt_exclusao IS NULL;

-- Tornar ativo NOT NULL
ALTER TABLE clientes ALTER COLUMN ativo SET NOT NULL;

-- Remover colunas de timestamp
ALTER TABLE clientes DROP COLUMN dt_criacao;
ALTER TABLE clientes DROP COLUMN dt_atualizacao;
ALTER TABLE clientes DROP COLUMN dt_exclusao;

-- Remover da tabela de histórico do Flyway
DELETE FROM flyway_schema_history WHERE version = '2';
```

---

## Notas Importantes

1. ⚠️ **Backup**: Sempre faça backup antes de executar migrations em produção
2. 🔒 **Imutabilidade**: Nunca modifique migrations já aplicadas em produção
3. 📊 **Testes**: Teste as migrations em ambiente de desenvolvimento/staging primeiro
4. 🔄 **Versionamento**: Siga o padrão `V{número}__{descrição}.sql`
5. 📝 **Documentação**: Mantenha este README atualizado com novas migrations

---

## Compatibilidade

- **PostgreSQL**: 12+
- **Flyway**: 9.x
- **Spring Boot**: 3.x
- **Java**: 21+
