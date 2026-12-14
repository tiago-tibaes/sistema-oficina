package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.impl.AprovarOrcamentoUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.shared.OrcamentoNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.valueobjects.StatusOrcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.repository.OrcamentoRepository;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.repository.OrdemServicoRepository;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.valueobjects.StatusOrdemServico;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("AprovarOrcamentoUseCase Tests")
class AprovarOrcamentoUseCaseTest {

    @Mock
    private OrcamentoRepository orcamentoRepository;

    @Mock
    private OrdemServicoRepository ordemServicoRepository;

    private AprovarOrcamentoUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        useCase = new AprovarOrcamentoUseCaseImpl(orcamentoRepository, ordemServicoRepository);
    }

    @Test
    @DisplayName("Deve aprovar orçamento e transicionar OS para EM_EXECUCAO")
    void deveAprovarOrcamentoETransicionarOSParaEmExecucao() {
        
        UUID ordemServicoId = UUID.randomUUID();
        UUID clienteId = UUID.randomUUID();
        UUID veiculoId = UUID.randomUUID();

        Orcamento orcamento = criarOrcamentoEnviado(ordemServicoId, clienteId);

        OrdemServico os = OrdemServico.criarNova(clienteId, veiculoId, "Manutenção");
        os.iniciarDiagnostico(); 
        os.aguardarAprovacao(); 

        when(orcamentoRepository.buscarPorId(any(UUID.class))).thenReturn(Optional.of(orcamento));
        when(orcamentoRepository.salvar(any(Orcamento.class))).thenAnswer(inv -> inv.getArgument(0));
        when(orcamentoRepository.salvarAutorizacao(any())).thenAnswer(inv -> inv.getArgument(0));
        when(ordemServicoRepository.buscarPorId(ordemServicoId)).thenReturn(Optional.of(os));
        when(ordemServicoRepository.salvar(any(OrdemServico.class))).thenAnswer(inv -> inv.getArgument(0));

        Orcamento resultado = useCase.execute(orcamento.getId(), clienteId, "Aprovado pelo cliente");

        assertEquals(StatusOrcamento.APROVADO, resultado.getStatus());
        assertTrue(resultado.getUltimaAutorizacao().isPresent());
        assertEquals("Aprovado pelo cliente", resultado.getUltimaAutorizacao().get().getObservacao());

        ArgumentCaptor<OrdemServico> osCaptor = ArgumentCaptor.forClass(OrdemServico.class);
        verify(ordemServicoRepository).salvar(osCaptor.capture());
        OrdemServico osSalva = osCaptor.getValue();
        assertEquals(StatusOrdemServico.EM_EXECUCAO, osSalva.getStatus().getValor());
        assertNotNull(osSalva.getDtInicioExecucao());
    }

    @Test
    @DisplayName("Deve criar registro de autorização ao aprovar")
    void deveCriarRegistroDeAutorizacaoAoAprovar() {
        
        UUID ordemServicoId = UUID.randomUUID();
        UUID clienteId = UUID.randomUUID();
        UUID veiculoId = UUID.randomUUID();

        Orcamento orcamento = criarOrcamentoEnviado(ordemServicoId, clienteId);

        OrdemServico os = OrdemServico.criarNova(clienteId, veiculoId, "Serviço");
        os.iniciarDiagnostico();
        os.aguardarAprovacao();

        when(orcamentoRepository.buscarPorId(any(UUID.class))).thenReturn(Optional.of(orcamento));
        when(orcamentoRepository.salvar(any(Orcamento.class))).thenAnswer(inv -> inv.getArgument(0));
        when(orcamentoRepository.salvarAutorizacao(any())).thenAnswer(inv -> inv.getArgument(0));
        when(ordemServicoRepository.buscarPorId(ordemServicoId)).thenReturn(Optional.of(os));
        when(ordemServicoRepository.salvar(any(OrdemServico.class))).thenAnswer(inv -> inv.getArgument(0));

        Orcamento resultado = useCase.execute(orcamento.getId(), clienteId, "OK");

        verify(orcamentoRepository).salvarAutorizacao(any());
        assertEquals(1, resultado.getAutorizacoes().size());
    }

    @Test
    @DisplayName("Deve lançar exceção quando orçamento não encontrado")
    void deveLancarExcecaoQuandoOrcamentoNaoEncontrado() {
        
        UUID orcamentoId = UUID.randomUUID();
        UUID clienteId = UUID.randomUUID();
        when(orcamentoRepository.buscarPorId(orcamentoId)).thenReturn(Optional.empty());

        assertThrows(OrcamentoNotFoundException.class,
                () -> useCase.execute(orcamentoId, clienteId, "Aprovado"));
    }

    @Test
    @DisplayName("Não deve transicionar OS quando não encontrada")
    void naoDeveTransicionarOSQuandoNaoEncontrada() {
        
        UUID ordemServicoId = UUID.randomUUID();
        UUID clienteId = UUID.randomUUID();

        Orcamento orcamento = criarOrcamentoEnviado(ordemServicoId, clienteId);

        when(orcamentoRepository.buscarPorId(any(UUID.class))).thenReturn(Optional.of(orcamento));
        when(orcamentoRepository.salvar(any(Orcamento.class))).thenAnswer(inv -> inv.getArgument(0));
        when(orcamentoRepository.salvarAutorizacao(any())).thenAnswer(inv -> inv.getArgument(0));
        when(ordemServicoRepository.buscarPorId(ordemServicoId)).thenReturn(Optional.empty());

        Orcamento resultado = useCase.execute(orcamento.getId(), clienteId, "Aprovado");

        assertEquals(StatusOrcamento.APROVADO, resultado.getStatus());
        
        verify(ordemServicoRepository, never()).salvar(any(OrdemServico.class));
    }

    private Orcamento criarOrcamentoEnviado(UUID ordemServicoId, UUID clienteId) {
        Orcamento orcamento = Orcamento.criar(ordemServicoId, clienteId);
        orcamento.adicionarItem("SERVICO", UUID.randomUUID(), "Serviço teste", 1, new BigDecimal("100.00"));
        orcamento.enviarParaAprovacao(7);
        return orcamento;
    }
}
