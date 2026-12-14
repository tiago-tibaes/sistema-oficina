package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.impl.ListarOrcamentosUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.repository.OrcamentoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ListarOrcamentosUseCase Tests")
class ListarOrcamentosUseCaseTest {

    @Mock
    private OrcamentoRepository orcamentoRepository;

    private ListarOrcamentosUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        useCase = new ListarOrcamentosUseCaseImpl(orcamentoRepository);
    }

    @Test
    @DisplayName("Deve listar todos os orçamentos")
    void deveListarTodosOsOrcamentos() {
        Orcamento o1 = Orcamento.criar(UUID.randomUUID(), UUID.randomUUID());
        Orcamento o2 = Orcamento.criar(UUID.randomUUID(), UUID.randomUUID());

        when(orcamentoRepository.listarTodos()).thenReturn(List.of(o1, o2));

        List<Orcamento> resultado = useCase.listarTodos();

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        verify(orcamentoRepository, times(1)).listarTodos();
    }

    @Test
    @DisplayName("Deve buscar orçamento por ID")
    void deveBuscarOrcamentoPorId() {
        UUID id = UUID.randomUUID();
        Orcamento orcamento = Orcamento.criar(UUID.randomUUID(), UUID.randomUUID());

        when(orcamentoRepository.buscarPorId(id)).thenReturn(Optional.of(orcamento));

        Optional<Orcamento> resultado = useCase.buscarPorId(id);

        assertTrue(resultado.isPresent());
        verify(orcamentoRepository, times(1)).buscarPorId(id);
    }

    @Test
    @DisplayName("Deve retornar Optional vazio quando orçamento não encontrado por ID")
    void deveRetornarVazioQuandoNaoEncontradoPorId() {
        UUID id = UUID.randomUUID();
        when(orcamentoRepository.buscarPorId(id)).thenReturn(Optional.empty());

        Optional<Orcamento> resultado = useCase.buscarPorId(id);

        assertTrue(resultado.isEmpty());
    }

    @Test
    @DisplayName("Deve buscar orçamento por ordem de serviço")
    void deveBuscarPorOrdemServico() {
        UUID ordemServicoId = UUID.randomUUID();
        Orcamento orcamento = Orcamento.criar(ordemServicoId, UUID.randomUUID());

        when(orcamentoRepository.buscarPorOrdemServicoId(ordemServicoId)).thenReturn(Optional.of(orcamento));

        Optional<Orcamento> resultado = useCase.buscarPorOrdemServicoId(ordemServicoId);

        assertTrue(resultado.isPresent());
        verify(orcamentoRepository, times(1)).buscarPorOrdemServicoId(ordemServicoId);
    }

    @Test
    @DisplayName("Deve buscar orçamentos por cliente")
    void deveBuscarPorCliente() {
        UUID clienteId = UUID.randomUUID();
        Orcamento o1 = Orcamento.criar(UUID.randomUUID(), clienteId);

        when(orcamentoRepository.buscarPorClienteId(clienteId)).thenReturn(List.of(o1));

        List<Orcamento> resultado = useCase.buscarPorClienteId(clienteId);

        assertEquals(1, resultado.size());
        verify(orcamentoRepository, times(1)).buscarPorClienteId(clienteId);
    }

    @Test
    @DisplayName("Deve buscar orçamentos aguardando aprovação")
    void deveBuscarAguardandoAprovacao() {
        when(orcamentoRepository.buscarAguardandoAprovacao()).thenReturn(List.of());

        List<Orcamento> resultado = useCase.buscarAguardandoAprovacao();

        assertNotNull(resultado);
        verify(orcamentoRepository, times(1)).buscarAguardandoAprovacao();
    }
}
