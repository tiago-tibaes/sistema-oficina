-- Adiciona suporte a CNPJ para clientes pessoa jurídica
-- Agora um cliente pode ser pessoa física (CPF) ou pessoa jurídica (CNPJ)

-- Remove a constraint NOT NULL do CPF (agora CPF ou CNPJ é obrigatório)
ALTER TABLE clientes ALTER COLUMN cpf DROP NOT NULL;

-- Adiciona a coluna CNPJ
ALTER TABLE clientes ADD COLUMN cnpj VARCHAR(18) UNIQUE;

-- Cria índice para o CNPJ
CREATE INDEX idx_clientes_cnpj ON clientes(cnpj);

-- Adiciona constraint para garantir que pelo menos CPF ou CNPJ está preenchido
ALTER TABLE clientes ADD CONSTRAINT chk_cpf_or_cnpj CHECK (cpf IS NOT NULL OR cnpj IS NOT NULL);
