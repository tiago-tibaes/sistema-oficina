-- Flyway migration: create veiculos table (PostgreSQL)
CREATE TABLE IF NOT EXISTS veiculos (
    id UUID PRIMARY KEY,
    placa VARCHAR(7) NOT NULL,
    marca VARCHAR(100) NOT NULL,
    modelo VARCHAR(100) NOT NULL,
    ano INTEGER NOT NULL,
    dt_criacao TIMESTAMP NOT NULL,
    dt_atualizacao TIMESTAMP,
    dt_exclusao TIMESTAMP
);

-- Unique constraint for placa (license plate must be unique)
CREATE UNIQUE INDEX IF NOT EXISTS ux_veiculos_placa ON veiculos(placa);

-- Index for better query performance on active vehicles
CREATE INDEX IF NOT EXISTS ix_veiculos_dt_exclusao ON veiculos(dt_exclusao);

-- Check constraints for data integrity
ALTER TABLE veiculos ADD CONSTRAINT chk_veiculos_ano
    CHECK (ano >= 1900 AND ano <= EXTRACT(YEAR FROM CURRENT_DATE) + 1);

-- Comments for documentation
COMMENT ON TABLE veiculos IS 'Tabela de veículos cadastrados no sistema';
COMMENT ON COLUMN veiculos.id IS 'Identificador único do veículo';
COMMENT ON COLUMN veiculos.placa IS 'Placa do veículo (formato brasileiro sem caracteres especiais)';
COMMENT ON COLUMN veiculos.marca IS 'Marca do veículo';
COMMENT ON COLUMN veiculos.modelo IS 'Modelo do veículo';
COMMENT ON COLUMN veiculos.ano IS 'Ano de fabricação do veículo';
COMMENT ON COLUMN veiculos.dt_criacao IS 'Data de criação do registro';
COMMENT ON COLUMN veiculos.dt_atualizacao IS 'Data da última atualização do registro';
COMMENT ON COLUMN veiculos.dt_exclusao IS 'Data de exclusão lógica (soft delete). NULL = ativo';
