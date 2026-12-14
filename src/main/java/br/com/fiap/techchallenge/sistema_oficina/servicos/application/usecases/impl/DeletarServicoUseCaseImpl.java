package br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.impl;

import br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.DeletarServicoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.models.Servico;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.shared.ServicoNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.repository.ServicoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class DeletarServicoUseCaseImpl implements DeletarServicoUseCase {

    private final ServicoRepository servicoRepository;

    public DeletarServicoUseCaseImpl(ServicoRepository servicoRepository) {
        this.servicoRepository = servicoRepository;
    }

    @Override
    @Transactional
    public void execute(UUID id) {
        Servico servico = servicoRepository.buscarPorId(id)
                .orElseThrow(() -> new ServicoNotFoundException("Serviço não encontrado com id: " + id));

        servico.excluir();
        servicoRepository.salvar(servico);
    }
}
