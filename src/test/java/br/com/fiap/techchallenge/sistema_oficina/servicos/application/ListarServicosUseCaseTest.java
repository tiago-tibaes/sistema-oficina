package br.com.fiap.techchallenge.sistema_oficina.servicos.application;

import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.impl.ListarServicosUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.shared.ServicoConverter;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.models.Servico;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.repository.ServicoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ListarServicosUseCase Tests")
class ListarServicosUseCaseTest {

    @Mock
    private ServicoRepository servicoRepository;

    @Mock
    private ServicoConverter converter;

    private ListarServicosUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        useCase = new ListarServicosUseCaseImpl(servicoRepository, converter);
    }

    @Nested
    @DisplayName("Listagem de serviços")
    class ListagemDeServicos {

        @Test
        @DisplayName("Deve retornar lista de serviços com sucesso")
        void deveRetornarListaDeServicosComSucesso() {
            Servico s1 = Servico.criar("Troca de óleo", "Desc1", new BigDecimal("150.00"), 60, "MANUTENCAO");
            Servico s2 = Servico.criar("Alinhamento", "Desc2", new BigDecimal("80.00"), 30, "ALINHAMENTO");
            ServicoResponseDTO dto1 = new ServicoResponseDTO(s1.getId(), "Troca de óleo", "Desc1", new BigDecimal("150.00"), 60, "MANUTENCAO", s1.getDtCriacao(), null, null);
            ServicoResponseDTO dto2 = new ServicoResponseDTO(s2.getId(), "Alinhamento", "Desc2", new BigDecimal("80.00"), 30, "ALINHAMENTO", s2.getDtCriacao(), null, null);

            when(servicoRepository.listarTodos()).thenReturn(List.of(s1, s2));
            when(converter.toResponseDTO(s1)).thenReturn(dto1);
            when(converter.toResponseDTO(s2)).thenReturn(dto2);

            List<ServicoResponseDTO> resultado = useCase.execute();

            assertNotNull(resultado);
            assertEquals(2, resultado.size());
            verify(servicoRepository, times(1)).listarTodos();
        }

        @Test
        @DisplayName("Deve retornar lista vazia quando não há serviços")
        void deveRetornarListaVaziaQuandoNaoHaServicos() {
            when(servicoRepository.listarTodos()).thenReturn(List.of());

            List<ServicoResponseDTO> resultado = useCase.execute();

            assertNotNull(resultado);
            assertTrue(resultado.isEmpty());
            verify(converter, never()).toResponseDTO(any());
        }
    }
}
