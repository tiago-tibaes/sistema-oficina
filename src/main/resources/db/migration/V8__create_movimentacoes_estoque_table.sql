-- Flyway migration: create movimentacoes_estoque table (PostgreSQL)
CREATE TABLE IF NOT EXISTS movimentacoes_estoque (
    id UUID PRIMARY KEY,
    item_id UUID NOT NULL,
    tipo_item VARCHAR(20) NOT NULL,
    tipo_movimentacao VARCHAR(20) NOT NULL,
    quantidade INTEGER NOT NULL,
    quantidade_anterior INTEGER NOT NULL,
    quantidade_atual INTEGER NOT NULL,
    observacao VARCHAR(500) NULL,
    data_movimentacao TIMESTAMP NOT NULL
);

-- Constraints para garantir valores válidos
ALTER TABLE movimentacoes_estoque
ADD CONSTRAINT chk_tipo_item CHECK (tipo_item IN ('PECA', 'INSUMO'));

ALTER TABLE movimentacoes_estoque
ADD CONSTRAINT chk_tipo_movimentacao CHECK (tipo_movimentacao IN ('ENTRADA', 'SAIDA'));

ALTER TABLE movimentacoes_estoque
ADD CONSTRAINT chk_quantidade_positiva CHECK (quantidade > 0);

-- Indexes para consultas frequentes
CREATE INDEX IF NOT EXISTS idx_movimentacoes_item ON movimentacoes_estoque(item_id, tipo_item);
CREATE INDEX IF NOT EXISTS idx_movimentacoes_data ON movimentacoes_estoque(data_movimentacao DESC);
