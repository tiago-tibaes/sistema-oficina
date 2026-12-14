-- Flyway migration: create clientes table (PostgreSQL)
CREATE TABLE IF NOT EXISTS insumos (
        id UUID PRIMARY KEY,
        nome VARCHAR(100) NOT NULL,
        marca VARCHAR(50),
        ano INTEGER NOT NULL,
        descricao VARCHAR(200) NOT NULL,
        tipo_base VARCHAR(50) NULL,
        viscosidade VARCHAR(50) NULL,
        codigo VARCHAR(50) NOT NULL,
        especificacao VARCHAR(200) NOT NULL,
        garantia_tempo INTEGER NOT NULL,
        quantidade INTEGER NOT NULL,
        data_criacao TIMESTAMP NOT NULL,
        data_atualizacao TIMESTAMP NULL,
        data_exclusao TIMESTAMP NULL
);

-- Optional unique constraints (domain validates; database enforces uniqueness if desired)
CREATE UNIQUE INDEX IF NOT EXISTS ux_insumos_codigo ON insumos(codigo);
