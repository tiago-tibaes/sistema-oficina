package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.impl.CriarOrcamentoUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.repository.OrcamentoRepository;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.shared.OrcamentoException;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.valueobjects.StatusOrcamento;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CriarOrcamentoUseCase Tests")
class CriarOrcamentoUseCaseTest {

    @Mock
    private OrcamentoRepository orcamentoRepository;

    private CriarOrcamentoUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        useCase = new CriarOrcamentoUseCaseImpl(orcamentoRepository);
    }

    @Test
    @DisplayName("Deve criar orçamento com sucesso")
    void deveCriarOrcamentoComSucesso() {
        UUID ordemServicoId = UUID.randomUUID();
        UUID clienteId = UUID.randomUUID();

        when(orcamentoRepository.buscarPorOrdemServicoId(ordemServicoId)).thenReturn(Optional.empty());
        when(orcamentoRepository.salvar(any(Orcamento.class))).thenAnswer(inv -> inv.getArgument(0));

        Orcamento resultado = useCase.execute(ordemServicoId, clienteId);

        assertNotNull(resultado);
        assertEquals(StatusOrcamento.RASCUNHO, resultado.getStatus());
        assertEquals(ordemServicoId, resultado.getOrdemServicoId());
        assertEquals(clienteId, resultado.getClienteId());
        verify(orcamentoRepository, times(1)).salvar(any(Orcamento.class));
    }

    @Test
    @DisplayName("Deve lançar OrcamentoException quando já existe orçamento para a OS")
    void deveLancarExcecaoQuandoJaExisteOrcamento() {
        UUID ordemServicoId = UUID.randomUUID();
        UUID clienteId = UUID.randomUUID();
        Orcamento orcamentoExistente = Orcamento.criar(ordemServicoId, clienteId);

        when(orcamentoRepository.buscarPorOrdemServicoId(ordemServicoId))
                .thenReturn(Optional.of(orcamentoExistente));

        assertThrows(OrcamentoException.class, () -> useCase.execute(ordemServicoId, clienteId));
        verify(orcamentoRepository, never()).salvar(any());
    }
}
