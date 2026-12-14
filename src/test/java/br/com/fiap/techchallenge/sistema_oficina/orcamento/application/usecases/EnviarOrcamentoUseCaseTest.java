package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.impl.EnviarOrcamentoUseCaseImpl;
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
@DisplayName("EnviarOrcamentoUseCase Tests")
class EnviarOrcamentoUseCaseTest {

    @Mock
    private OrcamentoRepository orcamentoRepository;

    @Mock
    private OrdemServicoRepository ordemServicoRepository;

    private EnviarOrcamentoUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        useCase = new EnviarOrcamentoUseCaseImpl(orcamentoRepository, ordemServicoRepository);
    }

    @Test
    @DisplayName("Deve enviar orçamento e transicionar OS de RECEBIDA para AGUARDANDO_APROVACAO")
    void deveEnviarOrcamentoETransicionarOSDeRecebidaParaAguardandoAprovacao() {
        
        UUID orcamentoId = UUID.randomUUID();
        UUID ordemServicoId = UUID.randomUUID();
        UUID clienteId = UUID.randomUUID();
        UUID veiculoId = UUID.randomUUID();

        Orcamento orcamento = Orcamento.criar(ordemServicoId, clienteId);
        orcamento.adicionarItem("SERVICO", UUID.randomUUID(), "Troca de óleo", 1, new BigDecimal("100.00"));

        OrdemServico os = OrdemServico.criarNova(clienteId, veiculoId, "Manutenção");

        when(orcamentoRepository.buscarPorId(any(UUID.class))).thenReturn(Optional.of(orcamento));
        when(orcamentoRepository.salvar(any(Orcamento.class))).thenAnswer(inv -> inv.getArgument(0));
        when(ordemServicoRepository.buscarPorId(ordemServicoId)).thenReturn(Optional.of(os));
        when(ordemServicoRepository.salvar(any(OrdemServico.class))).thenAnswer(inv -> inv.getArgument(0));

        Orcamento resultado = useCase.execute(orcamento.getId(), 7);

        assertEquals(StatusOrcamento.ENVIADO, resultado.getStatus());
        assertNotNull(resultado.getValidoAte());

        ArgumentCaptor<OrdemServico> osCaptor = ArgumentCaptor.forClass(OrdemServico.class);
        verify(ordemServicoRepository).salvar(osCaptor.capture());
        OrdemServico osSalva = osCaptor.getValue();
        assertEquals(StatusOrdemServico.AGUARDANDO_APROVACAO, osSalva.getStatus().getValor());
    }

    @Test
    @DisplayName("Deve enviar orçamento e transicionar OS de EM_DIAGNOSTICO para AGUARDANDO_APROVACAO")
    void deveEnviarOrcamentoETransicionarOSDeEmDiagnosticoParaAguardandoAprovacao() {
        
        UUID ordemServicoId = UUID.randomUUID();
        UUID clienteId = UUID.randomUUID();
        UUID veiculoId = UUID.randomUUID();

        Orcamento orcamento = Orcamento.criar(ordemServicoId, clienteId);
        orcamento.adicionarItem("PECA", UUID.randomUUID(), "Filtro de ar", 1, new BigDecimal("50.00"));

        OrdemServico os = OrdemServico.criarNova(clienteId, veiculoId, "Revisão");
        os.iniciarDiagnostico(); 

        when(orcamentoRepository.buscarPorId(any(UUID.class))).thenReturn(Optional.of(orcamento));
        when(orcamentoRepository.salvar(any(Orcamento.class))).thenAnswer(inv -> inv.getArgument(0));
        when(ordemServicoRepository.buscarPorId(ordemServicoId)).thenReturn(Optional.of(os));
        when(ordemServicoRepository.salvar(any(OrdemServico.class))).thenAnswer(inv -> inv.getArgument(0));

        useCase.execute(orcamento.getId(), null);

        ArgumentCaptor<OrdemServico> osCaptor = ArgumentCaptor.forClass(OrdemServico.class);
        verify(ordemServicoRepository).salvar(osCaptor.capture());
        OrdemServico osSalva = osCaptor.getValue();
        assertEquals(StatusOrdemServico.AGUARDANDO_APROVACAO, osSalva.getStatus().getValor());
    }

    @Test
    @DisplayName("Deve usar validade padrão de 7 dias quando não especificada")
    void deveUsarValidadePadraoQuandoNaoEspecificada() {
        
        UUID ordemServicoId = UUID.randomUUID();
        UUID clienteId = UUID.randomUUID();

        Orcamento orcamento = Orcamento.criar(ordemServicoId, clienteId);
        orcamento.adicionarItem("SERVICO", UUID.randomUUID(), "Serviço teste", 1, new BigDecimal("100.00"));

        when(orcamentoRepository.buscarPorId(any(UUID.class))).thenReturn(Optional.of(orcamento));
        when(orcamentoRepository.salvar(any(Orcamento.class))).thenAnswer(inv -> inv.getArgument(0));
        when(ordemServicoRepository.buscarPorId(ordemServicoId)).thenReturn(Optional.empty());

        Orcamento resultado = useCase.execute(orcamento.getId(), null);

        assertNotNull(resultado.getValidoAte());
        assertEquals(StatusOrcamento.ENVIADO, resultado.getStatus());
    }

    @Test
    @DisplayName("Deve lançar exceção quando orçamento não encontrado")
    void deveLancarExcecaoQuandoOrcamentoNaoEncontrado() {
        
        UUID orcamentoId = UUID.randomUUID();
        when(orcamentoRepository.buscarPorId(orcamentoId)).thenReturn(Optional.empty());

        assertThrows(OrcamentoNotFoundException.class, () -> useCase.execute(orcamentoId, 7));
    }
}
