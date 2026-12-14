package br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.impl;

import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.AtualizarServicoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.shared.ServicoConverter;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.models.Servico;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.shared.ServicoNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.repository.ServicoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class AtualizarServicoUseCaseImpl implements AtualizarServicoUseCase {

    private final ServicoRepository servicoRepository;
    private final ServicoConverter converter;

    public AtualizarServicoUseCaseImpl(ServicoRepository servicoRepository, ServicoConverter converter) {
        this.servicoRepository = servicoRepository;
        this.converter = converter;
    }

    @Override
    @Transactional
    public ServicoResponseDTO execute(UUID id, ServicoRequestDTO request) {
        Servico servico = servicoRepository.buscarPorId(id)
                .orElseThrow(() -> new ServicoNotFoundException("Serviço não encontrado com id: " + id));

        servico.atualizarDados(
                request.nome(),
                request.descricao(),
                request.preco(),
                request.tempoEstimado(),
                request.categoria()
        );

        Servico servicoAtualizado = servicoRepository.salvar(servico);
        return converter.toResponseDTO(servicoAtualizado);
    }
}
