package br.com.fiap.techchallenge.sistema_oficina.servicos.application;

import br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.impl.DeletarServicoUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.models.Servico;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.repository.ServicoRepository;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.shared.ServicoNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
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
@DisplayName("DeletarServicoUseCase Tests")
class DeletarServicoUseCaseTest {

    @Mock
    private ServicoRepository servicoRepository;

    private DeletarServicoUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        useCase = new DeletarServicoUseCaseImpl(servicoRepository);
    }

    @Nested
    @DisplayName("Deleção de serviço")
    class DelecaoDeServico {

        @Test
        @DisplayName("Deve deletar serviço com sucesso")
        void deveDeletarServicoComSucesso() {
            UUID id = UUID.randomUUID();
            Servico servico = Servico.criar("Troca de óleo", "Desc", new BigDecimal("150.00"), 60, "MANUTENCAO");

            when(servicoRepository.buscarPorId(id)).thenReturn(Optional.of(servico));
            when(servicoRepository.salvar(any(Servico.class))).thenReturn(servico);

            assertDoesNotThrow(() -> useCase.execute(id));

            verify(servicoRepository, times(1)).buscarPorId(id);
            verify(servicoRepository, times(1)).salvar(any(Servico.class));
        }

        @Test
        @DisplayName("Deve lançar ServicoNotFoundException quando serviço não encontrado")
        void deveLancarExcecaoQuandoServicoNaoEncontrado() {
            UUID id = UUID.randomUUID();
            when(servicoRepository.buscarPorId(id)).thenReturn(Optional.empty());

            assertThrows(ServicoNotFoundException.class, () -> useCase.execute(id));
            verify(servicoRepository, never()).salvar(any());
        }
    }
}
