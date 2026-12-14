package br.com.fiap.techchallenge.sistema_oficina.ordemservico.api;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.*;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.*;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.shared.OrdemServicoConverter;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;

@RestController
@RequestMapping("/api/ordens-servico")
public class OrdemServicoController {

    private final ListarOrdensServicoUseCase listar;
    private final BuscarOrdemServicoPorIdUseCase buscarPorId;
    private final CriarOrdemServicoUseCase criarOrdemServico;
    private final AdicionarItemOrdemServicoUseCase adicionarItem;
    private final AtualizarStatusOrdemServicoUseCase atualizarStatus;
    private final AprovarOrcamentoUseCase aprovarOrcamento;
    private final CalcularTempoMedioExecucaoUseCase calcularTempoMedio;
    private final OrdemServicoConverter converter;

    public OrdemServicoController(ListarOrdensServicoUseCase listar,
                                   BuscarOrdemServicoPorIdUseCase buscarPorId,
                                   CriarOrdemServicoUseCase criarOrdemServico,
                                   AdicionarItemOrdemServicoUseCase adicionarItem,
                                   AtualizarStatusOrdemServicoUseCase atualizarStatus,
                                   AprovarOrcamentoUseCase aprovarOrcamento,
                                   CalcularTempoMedioExecucaoUseCase calcularTempoMedio,
                                   OrdemServicoConverter converter) {
        this.listar = listar;
        this.buscarPorId = buscarPorId;
        this.criarOrdemServico = criarOrdemServico;
        this.adicionarItem = adicionarItem;
        this.atualizarStatus = atualizarStatus;
        this.aprovarOrcamento = aprovarOrcamento;
        this.calcularTempoMedio = calcularTempoMedio;
        this.converter = converter;
    }

    @PostMapping
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<OrdemServicoResponseDTO> criar(@RequestBody CriarOrdemServicoRequestDTO request) {
        OrdemServicoResponseDTO response = criarOrdemServico.execute(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<List<OrdemServicoResponseDTO>> listar() {
        List<OrdemServicoResponseDTO> resposta = listar.execute()
            .stream()
            .map(converter::toResponse)
            .toList();
        return ResponseEntity.ok(resposta);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('admin') or hasRole('cliente')")
    public ResponseEntity<OrdemServicoResponseDTO> buscar(@PathVariable("id") UUID id) {
        OrdemServico os = buscarPorId.execute(id);
        return ResponseEntity.ok(converter.toResponse(os));
    }

    @PostMapping("/{id}/itens")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<OrdemServicoResponseDTO> adicionarItem(
            @PathVariable("id") UUID id,
            @RequestBody ItemOrdemServicoRequestDTO request) {
        OrdemServicoResponseDTO response = adicionarItem.execute(id, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}/iniciar-diagnostico")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<OrdemServicoResponseDTO> iniciarDiagnostico(@PathVariable("id") UUID id) {
        OrdemServicoResponseDTO response = atualizarStatus.iniciarDiagnostico(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/aguardar-aprovacao")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<OrdemServicoResponseDTO> aguardarAprovacao(@PathVariable("id") UUID id) {
        OrdemServicoResponseDTO response = atualizarStatus.aguardarAprovacao(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/iniciar-execucao")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<OrdemServicoResponseDTO> iniciarExecucao(@PathVariable("id") UUID id) {
        OrdemServicoResponseDTO response = atualizarStatus.iniciarExecucao(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/finalizar")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<OrdemServicoResponseDTO> finalizar(@PathVariable("id") UUID id) {
        OrdemServicoResponseDTO response = atualizarStatus.finalizar(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/entregar")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<OrdemServicoResponseDTO> entregar(@PathVariable("id") UUID id) {
        OrdemServicoResponseDTO response = atualizarStatus.entregar(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/aprovar")
    @PreAuthorize("hasRole('cliente') or hasRole('admin')")
    public ResponseEntity<OrdemServicoResponseDTO> aprovarOrcamento(
            @PathVariable("id") UUID id,
            @RequestParam("clienteId") UUID clienteId) {
        OrdemServicoResponseDTO response = aprovarOrcamento.aprovar(id, clienteId);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/rejeitar")
    @PreAuthorize("hasRole('cliente') or hasRole('admin')")
    public ResponseEntity<OrdemServicoResponseDTO> rejeitarOrcamento(
            @PathVariable("id") UUID id,
            @RequestParam("clienteId") UUID clienteId,
            @RequestParam("motivo") String motivo) {
        OrdemServicoResponseDTO response = aprovarOrcamento.rejeitar(id, clienteId, motivo);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/metricas/tempo-medio-execucao")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<TempoMedioExecucaoDTO> getTempoMedioExecucao() {
        TempoMedioExecucaoDTO response = calcularTempoMedio.execute();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}/email-aprovacao")
    public ResponseEntity<String> processarRespostaEmail(
            @PathVariable("id") UUID id,
            @RequestParam("acao") String acao,
            @RequestParam("clienteId") UUID clienteId) {
        if ("APROVAR".equalsIgnoreCase(acao)) {
            aprovarOrcamento.aprovar(id, clienteId);
            return ResponseEntity.ok("Orçamento aprovado com sucesso. Obrigado!");
        } else if ("REJEITAR".equalsIgnoreCase(acao)) {
            aprovarOrcamento.rejeitar(id, clienteId, "Rejeitado via email");
            return ResponseEntity.ok("Orçamento rejeitado. Entraremos em contato em breve.");
        }
        return ResponseEntity.badRequest().body("Ação inválida. Use APROVAR ou REJEITAR.");
    }

}
