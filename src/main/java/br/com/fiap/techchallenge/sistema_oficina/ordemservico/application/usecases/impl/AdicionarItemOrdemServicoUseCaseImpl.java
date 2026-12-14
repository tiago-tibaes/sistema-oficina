package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.impl;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.ItemOrdemServicoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.OrdemServicoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.AdicionarItemOrdemServicoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.shared.OrdemServicoConverter;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared.OrdemServicoNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.valueobjects.TipoItemOS;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.repository.OrdemServicoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class AdicionarItemOrdemServicoUseCaseImpl implements AdicionarItemOrdemServicoUseCase {

    private final OrdemServicoRepository repository;
    private final OrdemServicoConverter converter;

    public AdicionarItemOrdemServicoUseCaseImpl(OrdemServicoRepository repository,
                                                 OrdemServicoConverter converter) {
        this.repository = repository;
        this.converter = converter;
    }

    @Override
    @Transactional
    public OrdemServicoResponseDTO execute(UUID ordemServicoId, ItemOrdemServicoRequestDTO request) {
        OrdemServico os = repository.buscarPorId(ordemServicoId)
                .orElseThrow(() -> new OrdemServicoNotFoundException(
                        "Ordem de Serviço não encontrada: " + ordemServicoId));

        TipoItemOS tipoItem = TipoItemOS.valueOf(request.tipoItem().toUpperCase());

        os.adicionarItem(
                tipoItem,
                request.itemId(),
                request.descricao(),
                request.quantidade(),
                request.valorUnitario()
        );

        OrdemServico saved = repository.salvar(os);
        return converter.toResponse(saved);
    }
}
