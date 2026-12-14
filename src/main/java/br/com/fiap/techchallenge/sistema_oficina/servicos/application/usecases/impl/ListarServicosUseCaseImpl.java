package br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.impl;

import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.ListarServicosUseCase;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.shared.ServicoConverter;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.repository.ServicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ListarServicosUseCaseImpl implements ListarServicosUseCase {

    private final ServicoRepository servicoRepository;
    private final ServicoConverter converter;

    public ListarServicosUseCaseImpl(ServicoRepository servicoRepository, ServicoConverter converter) {
        this.servicoRepository = servicoRepository;
        this.converter = converter;
    }

    @Override
    public List<ServicoResponseDTO> execute() {
        return servicoRepository.listarTodos().stream()
                .map(converter::toResponseDTO)
                .collect(Collectors.toList());
    }
}
