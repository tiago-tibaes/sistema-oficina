package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.shared;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.ItemOrdemServicoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.OrdemServicoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.ItemOrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrdemServicoConverter {

    public OrdemServicoResponseDTO toResponse(OrdemServico os) {
        List<ItemOrdemServicoResponseDTO> itensDTO = os.getItens().stream()
                .map(this::toItemResponse)
                .collect(Collectors.toList());

        return new OrdemServicoResponseDTO(
                os.getId(),
                os.getClienteId(),
                os.getVeiculoId(),
                os.getDescricao(),
                os.getValorTotal(),
                os.getStatus().getValor(),
                os.getStatus().getDescricao(),
                itensDTO,
                os.getDtCriacao(),
                os.getDtAtualizacao(),
                os.getDtExclusao(),
                os.getDtInicioExecucao(),
                os.getDtFimExecucao(),
                os.getTempoExecucaoMinutos()
        );
    }

    public ItemOrdemServicoResponseDTO toItemResponse(ItemOrdemServico item) {
        return new ItemOrdemServicoResponseDTO(
                item.getId(),
                item.getOrdemServicoId(),
                item.getTipoItem().name(),
                item.getTipoItem().getDescricao(),
                item.getItemId(),
                item.getDescricao(),
                item.getQuantidade(),
                item.getValorUnitario(),
                item.getValorTotal()
        );
    }
}
