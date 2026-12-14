package br.com.fiap.techchallenge.sistema_oficina.servicos.application;

import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.impl.BuscarServicoPorIdUseCaseImpl;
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
@DisplayName("BuscarServicoPorIdUseCase Tests")
class BuscarServicoPorIdUseCaseTest {

    @Mock
    private ServicoRepository servicoRepository;

    @Mock
    private ServicoConverter converter;

    private BuscarServicoPorIdUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        useCase = new BuscarServicoPorIdUseCaseImpl(servicoRepository, converter);
    }

    @Nested
    @DisplayName("Busca de serviço por ID")
    class BuscaPorId {

        @Test
        @DisplayName("Deve retornar serviço quando encontrado")
        void deveRetornarServicoQuandoEncontrado() {
            UUID id = UUID.randomUUID();
            Servico servico = Servico.criar("Troca de óleo", "Desc", new BigDecimal("150.00"), 60, "MANUTENCAO");
            ServicoResponseDTO responseEsperado = new ServicoResponseDTO(
                    id, "Troca de óleo", "Desc", new BigDecimal("150.00"), 60, "MANUTENCAO",
                    servico.getDtCriacao(), null, null
            );

            when(servicoRepository.buscarPorId(id)).thenReturn(Optional.of(servico));
            when(converter.toResponseDTO(any(Servico.class))).thenReturn(responseEsperado);

            ServicoResponseDTO resultado = useCase.execute(id);

            assertNotNull(resultado);
            assertEquals("Troca de óleo", resultado.nome());
            verify(servicoRepository, times(1)).buscarPorId(id);
            verify(converter, times(1)).toResponseDTO(any(Servico.class));
        }

        @Test
        @DisplayName("Deve lançar ServicoNotFoundException quando serviço não encontrado")
        void deveLancarExcecaoQuandoServicoNaoEncontrado() {
            UUID id = UUID.randomUUID();
            when(servicoRepository.buscarPorId(id)).thenReturn(Optional.empty());

            assertThrows(ServicoNotFoundException.class, () -> useCase.execute(id));
            verify(converter, never()).toResponseDTO(any());
        }
    }
}
