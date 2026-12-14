package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.impl.RejeitarOrcamentoUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.repository.OrcamentoRepository;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.shared.OrcamentoNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.valueobjects.StatusOrcamento;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("RejeitarOrcamentoUseCase Tests")
class RejeitarOrcamentoUseCaseTest {

    @Mock
    private OrcamentoRepository orcamentoRepository;

    private RejeitarOrcamentoUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        useCase = new RejeitarOrcamentoUseCaseImpl(orcamentoRepository);
    }

    @Test
    @DisplayName("Deve rejeitar orçamento com sucesso")
    void deveRejeitarOrcamentoComSucesso() {
        UUID orcamentoId = UUID.randomUUID();
        UUID clienteId = UUID.randomUUID();
        Orcamento orcamento = Orcamento.criar(UUID.randomUUID(), clienteId);
        orcamento.adicionarItem("SERVICO", UUID.randomUUID(), "Serviço teste", 1, new BigDecimal("100.00"));
        orcamento.enviarParaAprovacao(7);

        when(orcamentoRepository.buscarPorId(orcamentoId)).thenReturn(Optional.of(orcamento));
        when(orcamentoRepository.salvarAutorizacao(any())).thenAnswer(inv -> inv.getArgument(0));
        when(orcamentoRepository.salvar(any(Orcamento.class))).thenAnswer(inv -> inv.getArgument(0));

        Orcamento resultado = useCase.execute(orcamentoId, clienteId, "Preço alto");

        assertNotNull(resultado);
        assertEquals(StatusOrcamento.REJEITADO, resultado.getStatus());
        verify(orcamentoRepository, times(1)).salvarAutorizacao(any());
        verify(orcamentoRepository, times(1)).salvar(any(Orcamento.class));
    }

    @Test
    @DisplayName("Deve lançar OrcamentoNotFoundException quando orçamento não encontrado")
    void deveLancarExcecaoQuandoOrcamentoNaoEncontrado() {
        UUID orcamentoId = UUID.randomUUID();
        when(orcamentoRepository.buscarPorId(orcamentoId)).thenReturn(Optional.empty());

        assertThrows(OrcamentoNotFoundException.class,
                () -> useCase.execute(orcamentoId, UUID.randomUUID(), "Motivo"));
        verify(orcamentoRepository, never()).salvar(any());
    }
}
