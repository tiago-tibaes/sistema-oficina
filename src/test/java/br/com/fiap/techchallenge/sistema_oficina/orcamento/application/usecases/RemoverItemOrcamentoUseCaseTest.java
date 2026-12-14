package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.impl.RemoverItemOrcamentoUseCaseImpl;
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
@DisplayName("RemoverItemOrcamentoUseCase Tests")
class RemoverItemOrcamentoUseCaseTest {

    @Mock
    private OrcamentoRepository orcamentoRepository;

    private RemoverItemOrcamentoUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        useCase = new RemoverItemOrcamentoUseCaseImpl(orcamentoRepository);
    }

    @Test
    @DisplayName("Deve remover item do orçamento com sucesso")
    void deveRemoverItemDoOrcamentoComSucesso() {
        UUID orcamentoId = UUID.randomUUID();
        UUID servicoRefId = UUID.randomUUID();
        Orcamento orcamento = Orcamento.criar(UUID.randomUUID(), UUID.randomUUID());
        br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.ItemOrcamento item =
                orcamento.adicionarItem("SERVICO", servicoRefId, "Serviço teste", 1, new BigDecimal("100.00"));
        UUID itemId = item.getId();

        when(orcamentoRepository.buscarPorId(orcamentoId)).thenReturn(Optional.of(orcamento));
        when(orcamentoRepository.salvar(any(Orcamento.class))).thenAnswer(inv -> inv.getArgument(0));
        doNothing().when(orcamentoRepository).deletarItem(itemId);

        Orcamento resultado = useCase.execute(orcamentoId, itemId);

        assertNotNull(resultado);
        verify(orcamentoRepository, times(1)).deletarItem(itemId);
        verify(orcamentoRepository, times(1)).salvar(any(Orcamento.class));
    }

    @Test
    @DisplayName("Deve lançar OrcamentoNotFoundException quando orçamento não encontrado")
    void deveLancarExcecaoQuandoOrcamentoNaoEncontrado() {
        UUID orcamentoId = UUID.randomUUID();
        when(orcamentoRepository.buscarPorId(orcamentoId)).thenReturn(Optional.empty());

        assertThrows(OrcamentoNotFoundException.class,
                () -> useCase.execute(orcamentoId, UUID.randomUUID()));
        verify(orcamentoRepository, never()).salvar(any());
    }
}
