-- Flyway migration: create clientes table (PostgreSQL)
CREATE TABLE IF NOT EXISTS pecas (
    id UUID PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(200) NOT NULL,
    marca VARCHAR(50),
    modelo VARCHAR(50) NOT NULL,
    ano INTEGER NOT NULL,
    garantia_km INTEGER NOT NULL,
    garantia_tempo INTEGER NOT NULL,
    categoria VARCHAR(50) NOT NULL,
    codigo VARCHAR(50) NOT NULL,
    quantidade INTEGER NOT NULL,
    data_criacao TIMESTAMP NOT NULL,
    data_atualizacao TIMESTAMP NULL,
    data_exclusao TIMESTAMP NULL
);

-- Optional unique constraints (domain validates; database enforces uniqueness if desired)
CREATE UNIQUE INDEX IF NOT EXISTS ux_pecas_codigo ON pecas(codigo);
