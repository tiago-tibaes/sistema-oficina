package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.peca.impl;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.peca.DeletarPecaUseCase;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.peca.Peca;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.PecaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class DeletarPecaUseCaseImpl implements DeletarPecaUseCase {

    private final PecaRepository pecaRepository;

    public DeletarPecaUseCaseImpl(PecaRepository pecaRepository) {
        this.pecaRepository = pecaRepository;
    }

    @Override
    @Transactional
    public void execute(UUID id) {
        Peca peca = pecaRepository.buscarPorId(id)
                .orElseThrow(() -> new PecaNotFoundException("Peça não encontrada com id: " + id));

        peca.excluir();
        pecaRepository.salvar(peca);
    }
}
