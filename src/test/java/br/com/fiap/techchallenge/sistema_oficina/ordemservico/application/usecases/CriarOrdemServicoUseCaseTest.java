package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.repository.OrcamentoRepository;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.CriarOrdemServicoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.ItemOrdemServicoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.OrdemServicoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.impl.CriarOrdemServicoUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.shared.OrdemServicoConverter;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.repository.OrdemServicoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CriarOrdemServicoUseCase Tests")
class CriarOrdemServicoUseCaseTest {

    @Mock
    private OrdemServicoRepository ordemServicoRepository;

    @Mock
    private OrcamentoRepository orcamentoRepository;

    private OrdemServicoConverter converter;
    private CriarOrdemServicoUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        converter = new OrdemServicoConverter();
        useCase = new CriarOrdemServicoUseCaseImpl(ordemServicoRepository, orcamentoRepository, converter);
    }

    @Test
    @DisplayName("Deve criar OS sem itens e não gerar orçamento")
    void deveCriarOSSemItensENaoGerarOrcamento() {
        
        UUID clienteId = UUID.randomUUID();
        UUID veiculoId = UUID.randomUUID();
        CriarOrdemServicoRequestDTO request = new CriarOrdemServicoRequestDTO(
                clienteId, veiculoId, "Revisão geral", null
        );

        when(ordemServicoRepository.salvar(any(OrdemServico.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        OrdemServicoResponseDTO response = useCase.execute(request);

        assertNotNull(response);
        assertEquals(clienteId, response.clienteId());
        assertEquals(veiculoId, response.veiculoId());
        assertEquals("Revisão geral", response.descricao());
        assertEquals("RECEBIDA", response.status());
        assertTrue(response.itens().isEmpty());

        verify(orcamentoRepository, never()).salvar(any(Orcamento.class));
    }

    @Test
    @DisplayName("Deve criar OS com itens e gerar orçamento automaticamente")
    void deveCriarOSComItensEGerarOrcamentoAutomatico() {
        
        UUID clienteId = UUID.randomUUID();
        UUID veiculoId = UUID.randomUUID();
        UUID servicoId = UUID.randomUUID();
        UUID pecaId = UUID.randomUUID();

        List<ItemOrdemServicoRequestDTO> itens = List.of(
                new ItemOrdemServicoRequestDTO("SERVICO", servicoId, "Troca de óleo", 1, new BigDecimal("100.00")),
                new ItemOrdemServicoRequestDTO("PECA", pecaId, "Filtro de óleo", 1, new BigDecimal("50.00"))
        );

        CriarOrdemServicoRequestDTO request = new CriarOrdemServicoRequestDTO(
                clienteId, veiculoId, "Troca de óleo completa", itens
        );

        when(ordemServicoRepository.salvar(any(OrdemServico.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        when(orcamentoRepository.salvar(any(Orcamento.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        OrdemServicoResponseDTO response = useCase.execute(request);

        assertNotNull(response);
        assertEquals(2, response.itens().size());
        assertEquals(new BigDecimal("150.00"), response.valorTotal());

        ArgumentCaptor<Orcamento> orcamentoCaptor = ArgumentCaptor.forClass(Orcamento.class);
        verify(orcamentoRepository).salvar(orcamentoCaptor.capture());

        Orcamento orcamentoCriado = orcamentoCaptor.getValue();
        assertNotNull(orcamentoCriado);
        assertEquals(clienteId, orcamentoCriado.getClienteId());
        assertEquals(response.id(), orcamentoCriado.getOrdemServicoId());
        assertEquals(2, orcamentoCriado.getItens().size());
        assertEquals(new BigDecimal("150.00"), orcamentoCriado.getValorTotal());
    }

    @Test
    @DisplayName("Orçamento deve copiar todos os itens da OS")
    void orcamentoDeveCopiartodosItensDA_OS() {
        
        UUID clienteId = UUID.randomUUID();
        UUID veiculoId = UUID.randomUUID();

        List<ItemOrdemServicoRequestDTO> itens = List.of(
                new ItemOrdemServicoRequestDTO("SERVICO", UUID.randomUUID(), "Alinhamento", 1, new BigDecimal("80.00")),
                new ItemOrdemServicoRequestDTO("SERVICO", UUID.randomUUID(), "Balanceamento", 1, new BigDecimal("60.00")),
                new ItemOrdemServicoRequestDTO("INSUMO", UUID.randomUUID(), "Óleo 5W30", 4, new BigDecimal("25.00"))
        );

        CriarOrdemServicoRequestDTO request = new CriarOrdemServicoRequestDTO(
                clienteId, veiculoId, "Manutenção completa", itens
        );

        when(ordemServicoRepository.salvar(any(OrdemServico.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        when(orcamentoRepository.salvar(any(Orcamento.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        useCase.execute(request);

        ArgumentCaptor<Orcamento> orcamentoCaptor = ArgumentCaptor.forClass(Orcamento.class);
        verify(orcamentoRepository).salvar(orcamentoCaptor.capture());

        Orcamento orcamento = orcamentoCaptor.getValue();
        assertEquals(3, orcamento.getItens().size());

        assertEquals(new BigDecimal("240.00"), orcamento.getValorTotal());

        long servicos = orcamento.getItens().stream().filter(i -> i.isServico()).count();
        long insumos = orcamento.getItens().stream().filter(i -> i.isInsumo()).count();
        assertEquals(2, servicos);
        assertEquals(1, insumos);
    }
}
