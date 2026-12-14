package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.impl.AdicionarItemOrcamentoUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.repository.OrcamentoRepository;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.shared.OrcamentoNotFoundException;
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
@DisplayName("AdicionarItemOrcamentoUseCase Tests")
class AdicionarItemOrcamentoUseCaseTest {

    @Mock
    private OrcamentoRepository orcamentoRepository;

    private AdicionarItemOrcamentoUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        useCase = new AdicionarItemOrcamentoUseCaseImpl(orcamentoRepository);
    }

    @Test
    @DisplayName("Deve adicionar item ao orçamento com sucesso")
    void deveAdicionarItemAoOrcamentoComSucesso() {
        UUID orcamentoId = UUID.randomUUID();
        UUID itemId = UUID.randomUUID();
        Orcamento orcamento = Orcamento.criar(UUID.randomUUID(), UUID.randomUUID());

        when(orcamentoRepository.buscarPorId(orcamentoId)).thenReturn(Optional.of(orcamento));
        when(orcamentoRepository.salvar(any(Orcamento.class))).thenAnswer(inv -> inv.getArgument(0));

        Orcamento resultado = useCase.execute(orcamentoId, "SERVICO", itemId, "Serviço teste", 1, new BigDecimal("100.00"));

        assertNotNull(resultado);
        assertEquals(1, resultado.getItens().size());
        verify(orcamentoRepository, times(1)).salvar(any(Orcamento.class));
    }

    @Test
    @DisplayName("Deve lançar OrcamentoNotFoundException quando orçamento não encontrado")
    void deveLancarExcecaoQuandoOrcamentoNaoEncontrado() {
        UUID orcamentoId = UUID.randomUUID();
        when(orcamentoRepository.buscarPorId(orcamentoId)).thenReturn(Optional.empty());

        assertThrows(OrcamentoNotFoundException.class,
                () -> useCase.execute(orcamentoId, "SERVICO", UUID.randomUUID(), "Desc", 1, new BigDecimal("100.00")));
        verify(orcamentoRepository, never()).salvar(any());
    }
}
