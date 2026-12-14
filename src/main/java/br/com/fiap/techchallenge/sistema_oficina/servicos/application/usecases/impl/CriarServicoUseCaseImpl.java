package br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.impl;

import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.CriarServicoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.shared.ServicoConverter;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.models.Servico;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.repository.ServicoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CriarServicoUseCaseImpl implements CriarServicoUseCase {

    private final ServicoRepository servicoRepository;
    private final ServicoConverter converter;

    public CriarServicoUseCaseImpl(ServicoRepository servicoRepository, ServicoConverter converter) {
        this.servicoRepository = servicoRepository;
        this.converter = converter;
    }

    @Override
    @Transactional
    public ServicoResponseDTO execute(ServicoRequestDTO request) {
        Servico novoServico = Servico.criar(
                request.nome(),
                request.descricao(),
                request.preco(),
                request.tempoEstimado(),
                request.categoria()
        );
        Servico servicoSalvo = servicoRepository.salvar(novoServico);
        return converter.toResponseDTO(servicoSalvo);
    }
}
