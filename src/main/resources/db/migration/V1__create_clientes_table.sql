-- Flyway migration: create clientes table (PostgreSQL)
CREATE TABLE IF NOT EXISTS clientes (
    id UUID PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    telefone VARCHAR(50),
    cpf VARCHAR(11) NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE
);

-- Optional unique constraints (domain validates; database enforces uniqueness if desired)
CREATE UNIQUE INDEX IF NOT EXISTS ux_clientes_cpf ON clientes(cpf);
CREATE UNIQUE INDEX IF NOT EXISTS ux_clientes_email ON clientes(email);
