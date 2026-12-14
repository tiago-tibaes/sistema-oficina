package br.com.fiap.techchallenge.sistema_oficina.servicos.application;

import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.impl.AtualizarServicoUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.shared.ServicoConverter;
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
@DisplayName("AtualizarServicoUseCase Tests")
class AtualizarServicoUseCaseTest {

    @Mock
    private ServicoRepository servicoRepository;

    @Mock
    private ServicoConverter converter;

    private AtualizarServicoUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        useCase = new AtualizarServicoUseCaseImpl(servicoRepository, converter);
    }

    @Nested
    @DisplayName("Atualização de serviço")
    class AtualizacaoDeServico {

        @Test
        @DisplayName("Deve atualizar serviço com sucesso")
        void deveAtualizarServicoComSucesso() {
            UUID id = UUID.randomUUID();
            Servico servicoExistente = Servico.criar("Nome antigo", "Desc antiga", new BigDecimal("100.00"), 30, "REVISAO");
            ServicoRequestDTO request = new ServicoRequestDTO(
                    "Novo nome", "Nova descrição", new BigDecimal("200.00"), 60, "MANUTENCAO"
            );
            ServicoResponseDTO responseEsperado = new ServicoResponseDTO(
                    id, request.nome(), request.descricao(), request.preco(),
                    request.tempoEstimado(), request.categoria(),
                    servicoExistente.getDtCriacao(), null, null
            );

            when(servicoRepository.buscarPorId(id)).thenReturn(Optional.of(servicoExistente));
            when(servicoRepository.salvar(any(Servico.class))).thenReturn(servicoExistente);
            when(converter.toResponseDTO(any(Servico.class))).thenReturn(responseEsperado);

            ServicoResponseDTO resultado = useCase.execute(id, request);

            assertNotNull(resultado);
            assertEquals(request.nome(), resultado.nome());
            verify(servicoRepository, times(1)).buscarPorId(id);
            verify(servicoRepository, times(1)).salvar(any(Servico.class));
        }

        @Test
        @DisplayName("Deve lançar ServicoNotFoundException quando serviço não encontrado")
        void deveLancarExcecaoQuandoServicoNaoEncontrado() {
            UUID id = UUID.randomUUID();
            ServicoRequestDTO request = new ServicoRequestDTO(
                    "Nome", "Desc", new BigDecimal("100.00"), 30, "REVISAO"
            );

            when(servicoRepository.buscarPorId(id)).thenReturn(Optional.empty());

            assertThrows(ServicoNotFoundException.class, () -> useCase.execute(id, request));
            verify(servicoRepository, never()).salvar(any());
        }
    }
}
