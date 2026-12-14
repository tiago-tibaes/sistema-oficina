package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.BuscarOrdemServicoPorIdUseCase;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.impl.BuscarOrdemServicoPorIdUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.ListarOrdensServicoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.impl.ListarOrdensServicoUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.repository.OrdemServicoRepository;

public class UseCasesTests {

    private static final UUID CLIENTE_ID = UUID.randomUUID();
    private static final UUID VEICULO_ID = UUID.randomUUID();

    @Test
    @DisplayName("ListarOrdensServicoUseCaseImpl deve retornar lista do repositório")
    void listarOrdensServico() {
        OrdemServicoRepository repo = mock(OrdemServicoRepository.class);
        List<OrdemServico> lista = Arrays.asList(
            OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Troca de óleo", new BigDecimal("150.00")),
            OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Alinhamento", new BigDecimal("80.00"))
        );
        when(repo.listarTodas()).thenReturn(lista);

        ListarOrdensServicoUseCase useCase = new ListarOrdensServicoUseCaseImpl(repo);
        List<OrdemServico> result = useCase.execute();

        assertEquals(2, result.size());
        verify(repo, times(1)).listarTodas();
    }

    @Test
    @DisplayName("ListarOrdensServicoUseCaseImpl deve retornar lista vazia quando não houver OS")
    void listarOrdensServicoVazia() {
        OrdemServicoRepository repo = mock(OrdemServicoRepository.class);
        when(repo.listarTodas()).thenReturn(List.of());

        ListarOrdensServicoUseCase useCase = new ListarOrdensServicoUseCaseImpl(repo);
        List<OrdemServico> result = useCase.execute();

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("BuscarOrdemServicoPorIdUseCaseImpl deve retornar OS quando existir")
    void buscarOrdemServicoPorId() {
        OrdemServicoRepository repo = mock(OrdemServicoRepository.class);
        UUID id = UUID.randomUUID();
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Troca de óleo", new BigDecimal("150.00"));
        when(repo.buscarPorId(id)).thenReturn(Optional.of(os));

        BuscarOrdemServicoPorIdUseCase useCase = new BuscarOrdemServicoPorIdUseCaseImpl(repo);
        OrdemServico found = useCase.execute(id);

        assertEquals(os, found);
        verify(repo, times(1)).buscarPorId(id);
    }

    @Test
    @DisplayName("BuscarOrdemServicoPorIdUseCaseImpl deve lançar exceção quando não existir")
    void buscarOrdemServicoNaoExiste() {
        OrdemServicoRepository repo = mock(OrdemServicoRepository.class);
        UUID id = UUID.randomUUID();
        when(repo.buscarPorId(id)).thenReturn(Optional.empty());

        BuscarOrdemServicoPorIdUseCase useCase = new BuscarOrdemServicoPorIdUseCaseImpl(repo);

        DomainException ex = assertThrows(DomainException.class, () -> useCase.execute(id));
        assertTrue(ex.getMessage().contains("não encontrada"));
    }
}
