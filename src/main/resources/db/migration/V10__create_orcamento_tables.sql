-- Tabela principal de Orçamentos
CREATE TABLE orcamentos (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    ordem_servico_id UUID NOT NULL,
    cliente_id UUID NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'RASCUNHO',
    valor_total DECIMAL(10, 2) NOT NULL DEFAULT 0,
    valido_ate TIMESTAMP,
    dt_criacao TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    dt_atualizacao TIMESTAMP,
    dt_envio TIMESTAMP,
    dt_resposta TIMESTAMP,
    CONSTRAINT fk_orcamento_ordem_servico FOREIGN KEY (ordem_servico_id) REFERENCES ordens_servico(id),
    CONSTRAINT fk_orcamento_cliente FOREIGN KEY (cliente_id) REFERENCES clientes(id),
    CONSTRAINT chk_orcamento_status CHECK (status IN ('RASCUNHO', 'ENVIADO', 'APROVADO', 'REJEITADO', 'EXPIRADO', 'CANCELADO'))
);

-- Índices para consultas frequentes
CREATE INDEX idx_orcamento_ordem_servico ON orcamentos(ordem_servico_id);
CREATE INDEX idx_orcamento_cliente ON orcamentos(cliente_id);
CREATE INDEX idx_orcamento_status ON orcamentos(status);

-- Tabela de Itens do Orçamento
CREATE TABLE itens_orcamento (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    orcamento_id UUID NOT NULL,
    tipo_item VARCHAR(20) NOT NULL,
    item_id UUID NOT NULL,
    descricao VARCHAR(500) NOT NULL,
    quantidade INTEGER NOT NULL,
    valor_unitario DECIMAL(10, 2) NOT NULL,
    valor_total DECIMAL(10, 2) NOT NULL,
    CONSTRAINT fk_item_orcamento FOREIGN KEY (orcamento_id) REFERENCES orcamentos(id) ON DELETE CASCADE,
    CONSTRAINT chk_tipo_item CHECK (tipo_item IN ('SERVICO', 'PECA', 'INSUMO'))
);

CREATE INDEX idx_item_orcamento_id ON itens_orcamento(orcamento_id);

-- Tabela de Autorizações (histórico de aprovações/rejeições)
CREATE TABLE autorizacoes_orcamento (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    orcamento_id UUID NOT NULL,
    cliente_id UUID NOT NULL,
    tipo VARCHAR(20) NOT NULL,
    observacao VARCHAR(1000),
    data_autorizacao TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_autorizacao_orcamento FOREIGN KEY (orcamento_id) REFERENCES orcamentos(id) ON DELETE CASCADE,
    CONSTRAINT fk_autorizacao_cliente FOREIGN KEY (cliente_id) REFERENCES clientes(id),
    CONSTRAINT chk_tipo_autorizacao CHECK (tipo IN ('APROVACAO', 'REJEICAO'))
);

CREATE INDEX idx_autorizacao_orcamento ON autorizacoes_orcamento(orcamento_id);
CREATE INDEX idx_autorizacao_cliente ON autorizacoes_orcamento(cliente_id);
