package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.shared;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.dtos.AutorizacaoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.dtos.ItemOrcamentoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.dtos.OrcamentoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Autorizacao;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.ItemOrcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;
import org.springframework.stereotype.Component;

@Component
public class OrcamentoConverter {

    public OrcamentoResponseDTO toResponseDTO(Orcamento orcamento) {
        return new OrcamentoResponseDTO(
                orcamento.getId(),
                orcamento.getOrdemServicoId(),
                orcamento.getClienteId(),
                orcamento.getStatus().name(),
                orcamento.getValorTotal(),
                orcamento.getValidoAte(),
                orcamento.getDtCriacao(),
                orcamento.getDtAtualizacao(),
                orcamento.getDtEnvio(),
                orcamento.getDtResposta(),
                orcamento.getItens().stream()
                        .map(this::toItemResponseDTO)
                        .toList(),
                orcamento.getAutorizacoes().stream()
                        .map(this::toAutorizacaoResponseDTO)
                        .toList()
        );
    }

    public ItemOrcamentoResponseDTO toItemResponseDTO(ItemOrcamento item) {
        return new ItemOrcamentoResponseDTO(
                item.getId(),
                item.getOrcamentoId(),
                item.getTipoItem(),
                item.getItemId(),
                item.getDescricao(),
                item.getQuantidade(),
                item.getValorUnitario(),
                item.getValorTotal()
        );
    }

    public AutorizacaoResponseDTO toAutorizacaoResponseDTO(Autorizacao autorizacao) {
        return new AutorizacaoResponseDTO(
                autorizacao.getId(),
                autorizacao.getOrcamentoId(),
                autorizacao.getClienteId(),
                autorizacao.getTipo().name(),
                autorizacao.getTipo().getDescricao(),
                autorizacao.getObservacao(),
                autorizacao.getDataAutorizacao()
        );
    }
}
