package br.com.fiap.techchallenge.sistema_oficina.estoque.api.movimentacao;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.movimentacao.MovimentacaoEstoqueRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.movimentacao.MovimentacaoEstoqueResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.movimentacao.*;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.TipoItem;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/estoque")
public class EstoqueController {

    private final RegistrarEntradaPecaUseCase registrarEntradaPeca;
    private final RegistrarSaidaPecaUseCase registrarSaidaPeca;
    private final RegistrarEntradaInsumoUseCase registrarEntradaInsumo;
    private final RegistrarSaidaInsumoUseCase registrarSaidaInsumo;
    private final ListarMovimentacoesUseCase listarMovimentacoes;

    public EstoqueController(RegistrarEntradaPecaUseCase registrarEntradaPeca,
                             RegistrarSaidaPecaUseCase registrarSaidaPeca,
                             RegistrarEntradaInsumoUseCase registrarEntradaInsumo,
                             RegistrarSaidaInsumoUseCase registrarSaidaInsumo,
                             ListarMovimentacoesUseCase listarMovimentacoes) {
        this.registrarEntradaPeca = registrarEntradaPeca;
        this.registrarSaidaPeca = registrarSaidaPeca;
        this.registrarEntradaInsumo = registrarEntradaInsumo;
        this.registrarSaidaInsumo = registrarSaidaInsumo;
        this.listarMovimentacoes = listarMovimentacoes;
    }

    @PostMapping("/pecas/entrada")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<MovimentacaoEstoqueResponseDTO> registrarEntradaPeca(
            @RequestBody MovimentacaoEstoqueRequestDTO dto) {
        MovimentacaoEstoqueResponseDTO response = registrarEntradaPeca.execute(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/pecas/saida")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<MovimentacaoEstoqueResponseDTO> registrarSaidaPeca(
            @RequestBody MovimentacaoEstoqueRequestDTO dto) {
        MovimentacaoEstoqueResponseDTO response = registrarSaidaPeca.execute(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/pecas/{id}/movimentacoes")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<List<MovimentacaoEstoqueResponseDTO>> listarMovimentacoesPeca(
            @PathVariable("id") UUID id) {
        List<MovimentacaoEstoqueResponseDTO> response = listarMovimentacoes.executePorItem(id, TipoItem.PECA);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/insumos/entrada")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<MovimentacaoEstoqueResponseDTO> registrarEntradaInsumo(
            @RequestBody MovimentacaoEstoqueRequestDTO dto) {
        MovimentacaoEstoqueResponseDTO response = registrarEntradaInsumo.execute(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/insumos/saida")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<MovimentacaoEstoqueResponseDTO> registrarSaidaInsumo(
            @RequestBody MovimentacaoEstoqueRequestDTO dto) {
        MovimentacaoEstoqueResponseDTO response = registrarSaidaInsumo.execute(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/insumos/{id}/movimentacoes")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<List<MovimentacaoEstoqueResponseDTO>> listarMovimentacoesInsumo(
            @PathVariable("id") UUID id) {
        List<MovimentacaoEstoqueResponseDTO> response = listarMovimentacoes.executePorItem(id, TipoItem.INSUMO);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/movimentacoes")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<List<MovimentacaoEstoqueResponseDTO>> listarTodasMovimentacoes() {
        List<MovimentacaoEstoqueResponseDTO> response = listarMovimentacoes.executeTodas();
        return ResponseEntity.ok(response);
    }

}
