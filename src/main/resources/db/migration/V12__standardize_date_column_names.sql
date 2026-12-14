-- Padronização de nomenclatura: data_ -> dt_
-- Todas as colunas de data/timestamp devem usar o prefixo dt_ para consistência

-- Tabela: pecas
ALTER TABLE pecas RENAME COLUMN data_criacao TO dt_criacao;
ALTER TABLE pecas RENAME COLUMN data_atualizacao TO dt_atualizacao;
ALTER TABLE pecas RENAME COLUMN data_exclusao TO dt_exclusao;

-- Tabela: insumos
ALTER TABLE insumos RENAME COLUMN data_criacao TO dt_criacao;
ALTER TABLE insumos RENAME COLUMN data_atualizacao TO dt_atualizacao;
ALTER TABLE insumos RENAME COLUMN data_exclusao TO dt_exclusao;

-- Tabela: servicos
ALTER TABLE servicos RENAME COLUMN data_criacao TO dt_criacao;
ALTER TABLE servicos RENAME COLUMN data_atualizacao TO dt_atualizacao;
ALTER TABLE servicos RENAME COLUMN data_exclusao TO dt_exclusao;

-- Tabela: movimentacoes_estoque
ALTER TABLE movimentacoes_estoque RENAME COLUMN data_movimentacao TO dt_movimentacao;

-- Tabela: autorizacoes_orcamento
ALTER TABLE autorizacoes_orcamento RENAME COLUMN data_autorizacao TO dt_autorizacao;
