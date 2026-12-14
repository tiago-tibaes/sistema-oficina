package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.impl.CancelarOrcamentoUseCaseImpl;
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

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CancelarOrcamentoUseCase Tests")
class CancelarOrcamentoUseCaseTest {

    @Mock
    private OrcamentoRepository orcamentoRepository;

    private CancelarOrcamentoUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        useCase = new CancelarOrcamentoUseCaseImpl(orcamentoRepository);
    }

    @Test
    @DisplayName("Deve cancelar orçamento com sucesso")
    void deveCancelarOrcamentoComSucesso() {
        UUID orcamentoId = UUID.randomUUID();
        Orcamento orcamento = Orcamento.criar(UUID.randomUUID(), UUID.randomUUID());

        when(orcamentoRepository.buscarPorId(orcamentoId)).thenReturn(Optional.of(orcamento));
        when(orcamentoRepository.salvar(any(Orcamento.class))).thenAnswer(inv -> inv.getArgument(0));

        Orcamento resultado = useCase.execute(orcamentoId);

        assertNotNull(resultado);
        assertEquals(StatusOrcamento.CANCELADO, resultado.getStatus());
        verify(orcamentoRepository, times(1)).salvar(any(Orcamento.class));
    }

    @Test
    @DisplayName("Deve lançar OrcamentoNotFoundException quando orçamento não encontrado")
    void deveLancarExcecaoQuandoOrcamentoNaoEncontrado() {
        UUID orcamentoId = UUID.randomUUID();
        when(orcamentoRepository.buscarPorId(orcamentoId)).thenReturn(Optional.empty());

        assertThrows(OrcamentoNotFoundException.class, () -> useCase.execute(orcamentoId));
        verify(orcamentoRepository, never()).salvar(any());
    }
}
