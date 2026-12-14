package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.dtos.VeiculoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.AtualizarVeiculoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.impl.AtualizarVeiculoUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.BuscarVeiculoPorIdUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.impl.BuscarVeiculoPorIdUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.CriarVeiculoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.impl.CriarVeiculoUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.DeletarVeiculoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.impl.DeletarVeiculoUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.ListarVeiculosUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.impl.ListarVeiculosUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.models.Veiculo;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.repository.VeiculoRepository;

public class UseCasesTests {

    @Test
    @DisplayName("CriarVeiculoUseCaseImpl deve salvar veículo válido")
    void criarVeiculo() {
        VeiculoRepository repo = mock(VeiculoRepository.class);
        when(repo.salvar(any())).thenAnswer(inv -> inv.getArgument(0));

        CriarVeiculoUseCase useCase = new CriarVeiculoUseCaseImpl(repo);
        VeiculoRequestDTO dto = new VeiculoRequestDTO(UUID.randomUUID(), "ABC1234", "Toyota", "Corolla", 2023);
        Veiculo result = useCase.execute(dto);

        assertNotNull(result.getId());
        verify(repo, times(1)).salvar(any());
    }

    @Test
    @DisplayName("BuscarVeiculoPorIdUseCaseImpl deve retornar veículo quando existir")
    void buscarVeiculoPorId() {
        VeiculoRepository repo = mock(VeiculoRepository.class);
        UUID id = UUID.randomUUID();
        Veiculo v = Veiculo.criarNovo("ABC1234", "Honda", "Civic", 2022);
        when(repo.buscarPorId(id)).thenReturn(Optional.of(v));

        BuscarVeiculoPorIdUseCase useCase = new BuscarVeiculoPorIdUseCaseImpl(repo);
        Veiculo found = useCase.execute(id);
        assertEquals(v, found);
    }

    @Test
    @DisplayName("BuscarVeiculoPorIdUseCaseImpl deve lançar exceção quando não existir")
    void buscarVeiculoNaoExiste() {
        VeiculoRepository repo = mock(VeiculoRepository.class);
        when(repo.buscarPorId(any())).thenReturn(Optional.empty());
        BuscarVeiculoPorIdUseCase useCase = new BuscarVeiculoPorIdUseCaseImpl(repo);
        assertThrows(DomainException.class, () -> useCase.execute(UUID.randomUUID()));
    }

    @Test
    @DisplayName("AtualizarVeiculoUseCaseImpl deve atualizar e salvar")
    void atualizarVeiculo() {
        VeiculoRepository repo = mock(VeiculoRepository.class);
        UUID id = UUID.randomUUID();
        Veiculo v = Veiculo.criarNovo("ABC1234", "Volkswagen", "Gol", 2020);
        when(repo.buscarPorId(id)).thenReturn(Optional.of(v));
        when(repo.salvar(any())).thenAnswer(inv -> inv.getArgument(0));

        AtualizarVeiculoUseCase useCase = new AtualizarVeiculoUseCaseImpl(repo);
        VeiculoRequestDTO dto = new VeiculoRequestDTO(null, v.getPlaca().getValor(), "Volkswagen", "Gol G6", 2021);
        Veiculo atualizado = useCase.execute(id, dto);

        assertEquals("Volkswagen", atualizado.getMarca().getValor());
        assertEquals("Gol G6", atualizado.getModelo().getValor());
        assertEquals(2021, atualizado.getAno().getValor());
        verify(repo, times(1)).salvar(v);
    }

    @Test
    @DisplayName("ListarVeiculosUseCaseImpl deve retornar lista do repositório")
    void listarVeiculos() {
        VeiculoRepository repo = mock(VeiculoRepository.class);
        List<Veiculo> lista = Arrays.asList(
                Veiculo.criarNovo("ABC1234", "Fiat", "Uno", 2020),
                Veiculo.criarNovo("XYZ9876", "Ford", "Ka", 2021)
        );
        when(repo.listarTodos()).thenReturn(lista);
        ListarVeiculosUseCase useCase = new ListarVeiculosUseCaseImpl(repo);
        assertEquals(2, useCase.execute().size());
    }

    @Test
    @DisplayName("DeletarVeiculoUseCaseImpl deve desativar e salvar (soft delete)")
    void deletarVeiculo() {
        VeiculoRepository repo = mock(VeiculoRepository.class);
        UUID id = UUID.randomUUID();
        Veiculo v = Veiculo.criarNovo("ABC1234", "Chevrolet", "Onix", 2022);
        when(repo.buscarPorId(id)).thenReturn(Optional.of(v));

        DeletarVeiculoUseCase useCase = new DeletarVeiculoUseCaseImpl(repo);
        useCase.execute(id);

        ArgumentCaptor<Veiculo> captor = ArgumentCaptor.forClass(Veiculo.class);
        verify(repo).salvar(captor.capture());
        assertFalse(captor.getValue().isAtivo());
    }
}
