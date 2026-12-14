package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.impl;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.repository.OrcamentoRepository;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.CriarOrdemServicoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.ItemOrdemServicoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.OrdemServicoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.CriarOrdemServicoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.shared.OrdemServicoConverter;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.ItemOrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.valueobjects.TipoItemOS;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.repository.OrdemServicoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CriarOrdemServicoUseCaseImpl implements CriarOrdemServicoUseCase {

    private final OrdemServicoRepository repository;
    private final OrcamentoRepository orcamentoRepository;
    private final OrdemServicoConverter converter;

    public CriarOrdemServicoUseCaseImpl(OrdemServicoRepository repository,
                                         OrcamentoRepository orcamentoRepository,
                                         OrdemServicoConverter converter) {
        this.repository = repository;
        this.orcamentoRepository = orcamentoRepository;
        this.converter = converter;
    }

    @Override
    @Transactional
    public OrdemServicoResponseDTO execute(CriarOrdemServicoRequestDTO request) {
        
        validarRequest(request);

        OrdemServico os = OrdemServico.criarNova(
                request.clienteId(),
                request.veiculoId(),
                request.descricao()
        );

        if (request.itens() != null && !request.itens().isEmpty()) {
            for (ItemOrdemServicoRequestDTO itemDTO : request.itens()) {
                TipoItemOS tipoItem = TipoItemOS.valueOf(itemDTO.tipoItem().toUpperCase());
                os.adicionarItem(
                        tipoItem,
                        itemDTO.itemId(),
                        itemDTO.descricao(),
                        itemDTO.quantidade(),
                        itemDTO.valorUnitario()
                );
            }
        }

        OrdemServico saved = repository.salvar(os);

        if (!saved.getItens().isEmpty()) {
            criarOrcamentoAutomatico(saved);
        }

        return converter.toResponse(saved);
    }

    private void criarOrcamentoAutomatico(OrdemServico os) {
        Orcamento orcamento = Orcamento.criar(os.getId(), os.getClienteId());

        for (ItemOrdemServico itemOS : os.getItens()) {
            orcamento.adicionarItem(
                    itemOS.getTipoItem().name(),
                    itemOS.getItemId(),
                    itemOS.getDescricao(),
                    itemOS.getQuantidade(),
                    itemOS.getValorUnitario()
            );
        }

        orcamentoRepository.salvar(orcamento);
    }

    private void validarRequest(CriarOrdemServicoRequestDTO request) {
        if (request.clienteId() == null) {
            throw new DomainException("Cliente é obrigatório");
        }
        if (request.veiculoId() == null) {
            throw new DomainException("Veículo é obrigatório");
        }
        if (request.descricao() == null || request.descricao().trim().isEmpty()) {
            throw new DomainException("Descrição é obrigatória");
        }
    }
}
