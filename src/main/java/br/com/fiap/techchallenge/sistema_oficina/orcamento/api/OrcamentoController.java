package br.com.fiap.techchallenge.sistema_oficina.orcamento.api;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.dtos.*;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.*;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.shared.OrcamentoConverter;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.shared.OrcamentoNotFoundException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/orcamentos")
public class OrcamentoController {

    private final CriarOrcamentoUseCase criarOrcamentoUseCase;
    private final AdicionarItemOrcamentoUseCase adicionarItemOrcamentoUseCase;
    private final RemoverItemOrcamentoUseCase removerItemOrcamentoUseCase;
    private final EnviarOrcamentoUseCase enviarOrcamentoUseCase;
    private final AprovarOrcamentoUseCase aprovarOrcamentoUseCase;
    private final RejeitarOrcamentoUseCase rejeitarOrcamentoUseCase;
    private final CancelarOrcamentoUseCase cancelarOrcamentoUseCase;
    private final ListarOrcamentosUseCase listarOrcamentosUseCase;
    private final OrcamentoConverter converter;

    public OrcamentoController(CriarOrcamentoUseCase criarOrcamentoUseCase,
                                AdicionarItemOrcamentoUseCase adicionarItemOrcamentoUseCase,
                                RemoverItemOrcamentoUseCase removerItemOrcamentoUseCase,
                                EnviarOrcamentoUseCase enviarOrcamentoUseCase,
                                AprovarOrcamentoUseCase aprovarOrcamentoUseCase,
                                RejeitarOrcamentoUseCase rejeitarOrcamentoUseCase,
                                CancelarOrcamentoUseCase cancelarOrcamentoUseCase,
                                ListarOrcamentosUseCase listarOrcamentosUseCase,
                                OrcamentoConverter converter) {
        this.criarOrcamentoUseCase = criarOrcamentoUseCase;
        this.adicionarItemOrcamentoUseCase = adicionarItemOrcamentoUseCase;
        this.removerItemOrcamentoUseCase = removerItemOrcamentoUseCase;
        this.enviarOrcamentoUseCase = enviarOrcamentoUseCase;
        this.aprovarOrcamentoUseCase = aprovarOrcamentoUseCase;
        this.rejeitarOrcamentoUseCase = rejeitarOrcamentoUseCase;
        this.cancelarOrcamentoUseCase = cancelarOrcamentoUseCase;
        this.listarOrcamentosUseCase = listarOrcamentosUseCase;
        this.converter = converter;
    }

    @PostMapping
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<OrcamentoResponseDTO> criar(@Valid @RequestBody OrcamentoRequestDTO request) {
        Orcamento orcamento = criarOrcamentoUseCase.execute(request.ordemServicoId(), request.clienteId());
        return ResponseEntity.status(HttpStatus.CREATED).body(converter.toResponseDTO(orcamento));
    }

    @GetMapping
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<List<OrcamentoResponseDTO>> listarTodos() {
        List<OrcamentoResponseDTO> response = listarOrcamentosUseCase.listarTodos().stream()
                .map(converter::toResponseDTO)
                .toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('admin') or hasRole('cliente')")
    public ResponseEntity<OrcamentoResponseDTO> buscarPorId(@PathVariable UUID id) {
        return listarOrcamentosUseCase.buscarPorId(id)
                .map(o -> ResponseEntity.ok(converter.toResponseDTO(o)))
                .orElseThrow(() -> new OrcamentoNotFoundException(id));
    }

    @GetMapping("/ordem-servico/{ordemServicoId}")
    @PreAuthorize("hasRole('admin') or hasRole('cliente')")
    public ResponseEntity<OrcamentoResponseDTO> buscarPorOrdemServicoId(@PathVariable UUID ordemServicoId) {
        return listarOrcamentosUseCase.buscarPorOrdemServicoId(ordemServicoId)
                .map(o -> ResponseEntity.ok(converter.toResponseDTO(o)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/cliente/{clienteId}")
    @PreAuthorize("hasRole('admin') or hasRole('cliente')")
    public ResponseEntity<List<OrcamentoResponseDTO>> buscarPorClienteId(@PathVariable UUID clienteId) {
        List<OrcamentoResponseDTO> response = listarOrcamentosUseCase.buscarPorClienteId(clienteId).stream()
                .map(converter::toResponseDTO)
                .toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/aguardando-aprovacao")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<List<OrcamentoResponseDTO>> buscarAguardandoAprovacao() {
        List<OrcamentoResponseDTO> response = listarOrcamentosUseCase.buscarAguardandoAprovacao().stream()
                .map(converter::toResponseDTO)
                .toList();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/itens")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<OrcamentoResponseDTO> adicionarItem(
            @PathVariable UUID id,
            @Valid @RequestBody ItemOrcamentoRequestDTO request) {
        Orcamento orcamento = adicionarItemOrcamentoUseCase.execute(
                id,
                request.tipoItem(),
                request.itemId(),
                request.descricao(),
                request.quantidade(),
                request.valorUnitario()
        );
        return ResponseEntity.ok(converter.toResponseDTO(orcamento));
    }

    @DeleteMapping("/{id}/itens/{itemId}")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<OrcamentoResponseDTO> removerItem(
            @PathVariable UUID id,
            @PathVariable UUID itemId) {
        Orcamento orcamento = removerItemOrcamentoUseCase.execute(id, itemId);
        return ResponseEntity.ok(converter.toResponseDTO(orcamento));
    }

    @PostMapping("/{id}/enviar")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<OrcamentoResponseDTO> enviarParaAprovacao(
            @PathVariable UUID id,
            @RequestBody(required = false) EnviarOrcamentoRequestDTO request) {
        Integer diasValidade = request != null ? request.diasValidade() : null;
        Orcamento orcamento = enviarOrcamentoUseCase.execute(id, diasValidade);
        return ResponseEntity.ok(converter.toResponseDTO(orcamento));
    }

    @PostMapping("/{id}/aprovar")
    @PreAuthorize("hasRole('cliente') or hasRole('admin')")
    public ResponseEntity<OrcamentoResponseDTO> aprovar(
            @PathVariable UUID id,
            @Valid @RequestBody AutorizacaoRequestDTO request) {
        Orcamento orcamento = aprovarOrcamentoUseCase.execute(id, request.clienteId(), request.observacao());
        return ResponseEntity.ok(converter.toResponseDTO(orcamento));
    }

    @PostMapping("/{id}/rejeitar")
    @PreAuthorize("hasRole('cliente') or hasRole('admin')")
    public ResponseEntity<OrcamentoResponseDTO> rejeitar(
            @PathVariable UUID id,
            @Valid @RequestBody AutorizacaoRequestDTO request) {
        Orcamento orcamento = rejeitarOrcamentoUseCase.execute(id, request.clienteId(), request.observacao());
        return ResponseEntity.ok(converter.toResponseDTO(orcamento));
    }

    @PostMapping("/{id}/cancelar")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<OrcamentoResponseDTO> cancelar(@PathVariable UUID id) {
        Orcamento orcamento = cancelarOrcamentoUseCase.execute(id);
        return ResponseEntity.ok(converter.toResponseDTO(orcamento));
    }

}
