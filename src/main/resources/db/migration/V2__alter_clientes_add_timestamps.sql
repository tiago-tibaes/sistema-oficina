-- Flyway migration: alter clientes table - replace ativo with timestamp fields
-- PostgreSQL

-- Step 1: Add new timestamp columns (nullable first to allow data migration)
ALTER TABLE clientes ADD COLUMN dt_criacao TIMESTAMP;
ALTER TABLE clientes ADD COLUMN dt_atualizacao TIMESTAMP;
ALTER TABLE clientes ADD COLUMN dt_exclusao TIMESTAMP;

-- Step 2: Populate dt_criacao for existing records
-- Set to current timestamp for all existing records
UPDATE clientes SET dt_criacao = CURRENT_TIMESTAMP WHERE dt_criacao IS NULL;

-- Step 3: Migrate existing 'ativo' data to 'dt_exclusao'
-- For inactive clients (ativo = false), set dt_exclusao to current timestamp
-- For active clients (ativo = true), dt_exclusao remains NULL
UPDATE clientes SET dt_exclusao = CURRENT_TIMESTAMP WHERE ativo = FALSE;

-- Step 4: Make dt_criacao NOT NULL (after populating existing data)
ALTER TABLE clientes ALTER COLUMN dt_criacao SET NOT NULL;

-- Step 5: Drop the old 'ativo' column
ALTER TABLE clientes DROP COLUMN ativo;

-- Comments for documentation
COMMENT ON COLUMN clientes.dt_criacao IS 'Data de criação do registro';
COMMENT ON COLUMN clientes.dt_atualizacao IS 'Data da última atualização do registro';
COMMENT ON COLUMN clientes.dt_exclusao IS 'Data de exclusão lógica (soft delete). NULL = ativo';
