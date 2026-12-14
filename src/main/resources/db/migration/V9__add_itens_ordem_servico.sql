-- Flyway migration: add itens_ordem_servico table and execution time fields (PostgreSQL)

-- Adiciona campos de rastreamento de tempo de execução na tabela ordens_servico
ALTER TABLE ordens_servico
ADD COLUMN IF NOT EXISTS dt_inicio_execucao TIMESTAMP NULL;

ALTER TABLE ordens_servico
ADD COLUMN IF NOT EXISTS dt_fim_execucao TIMESTAMP NULL;

-- Cria tabela de itens da ordem de serviço
CREATE TABLE IF NOT EXISTS itens_ordem_servico (
    id UUID PRIMARY KEY,
    ordem_servico_id UUID NOT NULL,
    tipo_item VARCHAR(20) NOT NULL,
    item_id UUID NOT NULL,
    descricao VARCHAR(500) NOT NULL,
    quantidade INTEGER NOT NULL,
    valor_unitario DECIMAL(10, 2) NOT NULL,
    valor_total DECIMAL(10, 2) NOT NULL,

    CONSTRAINT fk_item_ordem_servico FOREIGN KEY (ordem_servico_id)
        REFERENCES ordens_servico(id) ON DELETE CASCADE,
    CONSTRAINT chk_tipo_item_os CHECK (tipo_item IN ('SERVICO', 'PECA', 'INSUMO')),
    CONSTRAINT chk_quantidade_positiva CHECK (quantidade > 0),
    CONSTRAINT chk_valor_unitario_positivo CHECK (valor_unitario >= 0),
    CONSTRAINT chk_valor_total_positivo CHECK (valor_total >= 0)
);

-- Índices para consultas frequentes
CREATE INDEX IF NOT EXISTS idx_itens_os_ordem ON itens_ordem_servico(ordem_servico_id);
CREATE INDEX IF NOT EXISTS idx_itens_os_tipo ON itens_ordem_servico(tipo_item);
CREATE INDEX IF NOT EXISTS idx_itens_os_item ON itens_ordem_servico(item_id);

-- Índice para consultas de tempo de execução (métricas)
CREATE INDEX IF NOT EXISTS idx_ordens_servico_execucao ON ordens_servico(dt_inicio_execucao, dt_fim_execucao);
