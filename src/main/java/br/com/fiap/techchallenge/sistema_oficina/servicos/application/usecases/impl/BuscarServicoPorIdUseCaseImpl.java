package br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.impl;

import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.BuscarServicoPorIdUseCase;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.shared.ServicoConverter;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.models.Servico;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.shared.ServicoNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.repository.ServicoRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class BuscarServicoPorIdUseCaseImpl implements BuscarServicoPorIdUseCase {

    private final ServicoRepository servicoRepository;
    private final ServicoConverter converter;

    public BuscarServicoPorIdUseCaseImpl(ServicoRepository servicoRepository, ServicoConverter converter) {
        this.servicoRepository = servicoRepository;
        this.converter = converter;
    }

    @Override
    public ServicoResponseDTO execute(UUID id) {
        Servico servico = servicoRepository.buscarPorId(id)
                .orElseThrow(() -> new ServicoNotFoundException("Serviço não encontrado com id: " + id));
        return converter.toResponseDTO(servico);
    }
}
