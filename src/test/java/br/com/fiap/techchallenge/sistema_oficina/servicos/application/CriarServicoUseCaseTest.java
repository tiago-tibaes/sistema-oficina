package br.com.fiap.techchallenge.sistema_oficina.servicos.application;

import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.impl.CriarServicoUseCaseImpl;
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

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CriarServicoUseCase Tests")
class CriarServicoUseCaseTest {

    @Mock
    private ServicoRepository servicoRepository;

    @Mock
    private ServicoConverter converter;

    private CriarServicoUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        useCase = new CriarServicoUseCaseImpl(servicoRepository, converter);
    }

    @Nested
    @DisplayName("Criação de serviço")
    class CriacaoDeServico {

        @Test
        @DisplayName("Deve criar serviço com sucesso")
        void deveCriarServicoComSucesso() {
            ServicoRequestDTO request = new ServicoRequestDTO(
                    "Troca de óleo", "Troca completa de óleo", new BigDecimal("150.00"), 60, "MANUTENCAO"
            );
            Servico servicoCriado = Servico.criar(
                    request.nome(), request.descricao(), request.preco(), request.tempoEstimado(), request.categoria()
            );
            ServicoResponseDTO responseEsperado = new ServicoResponseDTO(
                    servicoCriado.getId(), request.nome(), request.descricao(),
                    request.preco(), request.tempoEstimado(), request.categoria(),
                    servicoCriado.getDtCriacao(), null, null
            );
            when(servicoRepository.salvar(any(Servico.class))).thenReturn(servicoCriado);
            when(converter.toResponseDTO(any(Servico.class))).thenReturn(responseEsperado);

            ServicoResponseDTO resultado = useCase.execute(request);

            assertNotNull(resultado);
            assertEquals(request.nome(), resultado.nome());
            assertEquals(request.preco(), resultado.preco());
            verify(servicoRepository, times(1)).salvar(any(Servico.class));
            verify(converter, times(1)).toResponseDTO(any(Servico.class));
        }

        @Test
        @DisplayName("Deve salvar serviço no repositório")
        void deveSalvarServicoNoRepositorio() {
            ServicoRequestDTO request = new ServicoRequestDTO(
                    "Alinhamento", "Alinhamento de rodas", new BigDecimal("80.00"), 45, "ALINHAMENTO"
            );
            Servico servicoCriado = Servico.criar(
                    request.nome(), request.descricao(), request.preco(), request.tempoEstimado(), request.categoria()
            );
            when(servicoRepository.salvar(any(Servico.class))).thenReturn(servicoCriado);
            when(converter.toResponseDTO(any(Servico.class))).thenReturn(
                    new ServicoResponseDTO(servicoCriado.getId(), request.nome(), request.descricao(),
                            request.preco(), request.tempoEstimado(), request.categoria(),
                            servicoCriado.getDtCriacao(), null, null)
            );

            useCase.execute(request);

            verify(servicoRepository, times(1)).salvar(any(Servico.class));
        }

        @Test
        @DisplayName("Deve lançar exceção para nome inválido")
        void deveLancarExcecaoParaNomeInvalido() {
            ServicoRequestDTO request = new ServicoRequestDTO(
                    "", "Descrição válida", new BigDecimal("100.00"), 30, "REVISAO"
            );

            assertThrows(Exception.class, () -> useCase.execute(request));
        }

        @Test
        @DisplayName("Deve lançar exceção para preço negativo")
        void deveLancarExcecaoParaPrecoNegativo() {
            ServicoRequestDTO request = new ServicoRequestDTO(
                    "Serviço válido", "Descrição válida", new BigDecimal("-10.00"), 30, "REVISAO"
            );

            assertThrows(Exception.class, () -> useCase.execute(request));
        }
    }
}
