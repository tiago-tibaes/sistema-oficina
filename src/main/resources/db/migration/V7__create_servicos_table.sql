-- Flyway migration: create servicos table (PostgreSQL)
CREATE TABLE IF NOT EXISTS servicos (
    id UUID PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(500) NOT NULL,
    preco DECIMAL(10, 2) NOT NULL,
    tempo_estimado INTEGER NOT NULL,
    categoria VARCHAR(50) NOT NULL,
    data_criacao TIMESTAMP NOT NULL,
    data_atualizacao TIMESTAMP NULL,
    data_exclusao TIMESTAMP NULL
);

-- Index para busca por categoria
CREATE INDEX IF NOT EXISTS idx_servicos_categoria ON servicos(categoria);

-- Index para busca por nome
CREATE INDEX IF NOT EXISTS idx_servicos_nome ON servicos(nome);
