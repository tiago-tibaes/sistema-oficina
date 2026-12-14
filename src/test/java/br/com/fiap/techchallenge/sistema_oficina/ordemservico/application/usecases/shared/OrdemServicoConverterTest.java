package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.shared;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.ItemOrdemServicoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.OrdemServicoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.valueobjects.TipoItemOS;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("OrdemServicoConverter Tests")
class OrdemServicoConverterTest {

    private OrdemServicoConverter converter;

    @BeforeEach
    void setUp() {
        converter = new OrdemServicoConverter();
    }

    @Test
    @DisplayName("Deve converter OrdemServico para OrdemServicoResponseDTO")
    void deveConverterOrdemServicoParaDTO() {
        UUID clienteId = UUID.randomUUID();
        UUID veiculoId = UUID.randomUUID();
        OrdemServico os = OrdemServico.criarNova(clienteId, veiculoId, "Troca de óleo", new BigDecimal("150.00"));

        OrdemServicoResponseDTO dto = converter.toResponse(os);

        assertNotNull(dto);
        assertEquals(os.getId(), dto.id());
        assertEquals(clienteId, dto.clienteId());
        assertEquals(veiculoId, dto.veiculoId());
        assertEquals("Troca de óleo", dto.descricao());
        assertEquals(new BigDecimal("150.00"), dto.valorTotal());
        assertEquals("RECEBIDA", dto.status());
        assertNotNull(dto.statusDescricao());
        assertNotNull(dto.dtCriacao());
        assertNull(dto.dtAtualizacao());
        assertNull(dto.dtExclusao());
        assertTrue(dto.itens().isEmpty());
    }

    @Test
    @DisplayName("Deve converter OrdemServico com itens para DTO")
    void deveConverterOrdemServicoComItensParaDTO() {
        UUID clienteId = UUID.randomUUID();
        UUID veiculoId = UUID.randomUUID();
        UUID itemId = UUID.randomUUID();
        OrdemServico os = OrdemServico.criarNova(clienteId, veiculoId, "Revisão completa", new BigDecimal("500.00"));

        os.adicionarItem(TipoItemOS.PECA, itemId, "Filtro de óleo", 2, new BigDecimal("30.00"));

        OrdemServicoResponseDTO dto = converter.toResponse(os);

        assertNotNull(dto);
        assertEquals(1, dto.itens().size());

        ItemOrdemServicoResponseDTO itemDTO = dto.itens().get(0);
        assertNotNull(itemDTO.id());
        assertEquals(os.getId(), itemDTO.ordemServicoId());
        assertEquals("PECA", itemDTO.tipoItem());
        assertEquals("Peça", itemDTO.tipoItemDescricao());
        assertEquals(itemId, itemDTO.itemId());
        assertEquals("Filtro de óleo", itemDTO.descricao());
        assertEquals(2, itemDTO.quantidade());
        assertEquals(new BigDecimal("30.00"), itemDTO.valorUnitario());
        assertEquals(new BigDecimal("60.00"), itemDTO.valorTotal());
    }

    @Test
    @DisplayName("Deve converter OrdemServico em execução para DTO")
    void deveConverterOrdemServicoEmExecucaoParaDTO() {
        UUID clienteId = UUID.randomUUID();
        UUID veiculoId = UUID.randomUUID();
        OrdemServico os = OrdemServico.criarNova(clienteId, veiculoId, "Troca de óleo", new BigDecimal("150.00"));
        
        os.iniciarDiagnostico();
        os.aguardarAprovacao();
        os.iniciarExecucao();

        OrdemServicoResponseDTO dto = converter.toResponse(os);

        assertNotNull(dto);
        assertEquals("EM_EXECUCAO", dto.status());
        assertNotNull(dto.dtInicioExecucao());
        assertNull(dto.dtFimExecucao());
    }

    @Test
    @DisplayName("Deve converter OrdemServico finalizada para DTO com tempo de execução")
    void deveConverterOrdemServicoFinalizadaParaDTOComTempoExecucao() {
        UUID clienteId = UUID.randomUUID();
        UUID veiculoId = UUID.randomUUID();
        OrdemServico os = OrdemServico.criarNova(clienteId, veiculoId, "Troca de óleo", new BigDecimal("150.00"));
        
        os.iniciarDiagnostico();
        os.aguardarAprovacao();
        os.iniciarExecucao();
        os.finalizar();

        OrdemServicoResponseDTO dto = converter.toResponse(os);

        assertNotNull(dto);
        assertEquals("FINALIZADA", dto.status());
        assertNotNull(dto.dtInicioExecucao());
        assertNotNull(dto.dtFimExecucao());
        assertNotNull(dto.tempoExecucaoMinutos());
    }

    @Test
    @DisplayName("Deve converter ItemOrdemServico para ItemOrdemServicoResponseDTO")
    void deveConverterItemOrdemServicoParaDTO() {
        UUID clienteId = UUID.randomUUID();
        UUID veiculoId = UUID.randomUUID();
        UUID itemId = UUID.randomUUID();
        OrdemServico os = OrdemServico.criarNova(clienteId, veiculoId, "Revisão", new BigDecimal("200.00"));
        
        os.adicionarItem(TipoItemOS.INSUMO, itemId, "Óleo Motor 5W30", 4, new BigDecimal("25.00"));

        var item = os.getItens().get(0);
        ItemOrdemServicoResponseDTO dto = converter.toItemResponse(item);

        assertNotNull(dto);
        assertEquals(item.getId(), dto.id());
        assertEquals(os.getId(), dto.ordemServicoId());
        assertEquals("INSUMO", dto.tipoItem());
        assertEquals("Insumo", dto.tipoItemDescricao());
        assertEquals(itemId, dto.itemId());
        assertEquals("Óleo Motor 5W30", dto.descricao());
        assertEquals(4, dto.quantidade());
        assertEquals(new BigDecimal("25.00"), dto.valorUnitario());
        assertEquals(new BigDecimal("100.00"), dto.valorTotal());
    }
}
