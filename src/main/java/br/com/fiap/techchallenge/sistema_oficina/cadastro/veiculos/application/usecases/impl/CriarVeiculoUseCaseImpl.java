package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.impl;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.dtos.VeiculoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.CriarVeiculoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.models.Veiculo;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.repository.VeiculoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CriarVeiculoUseCaseImpl implements CriarVeiculoUseCase {
    private final VeiculoRepository repository;

    public CriarVeiculoUseCaseImpl(VeiculoRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public Veiculo execute(VeiculoRequestDTO request) {
        Veiculo novo = Veiculo.criarNovo(request.clienteId(), request.placa(), request.marca(), request.modelo(), request.ano());
        return repository.salvar(novo);
    }
}
