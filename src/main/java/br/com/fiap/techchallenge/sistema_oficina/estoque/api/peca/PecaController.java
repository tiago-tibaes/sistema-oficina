package br.com.fiap.techchallenge.sistema_oficina.estoque.api.peca;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.peca.PecaRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.peca.PecaResponseDTO;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.peca.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/pecas")
public class PecaController {

    private final CriarPecaUseCase criar;
    private final AtualizarPecaUseCase atualizar;
    private final BuscarPecaPorIdUseCase buscarPorId;
    private final ListarPecaUseCase buscarTodos;
    private final DeletarPecaUseCase deletarPeca;

    public PecaController(CriarPecaUseCase criar,
                          AtualizarPecaUseCase atualizar,
                          BuscarPecaPorIdUseCase buscarPorId,
                          ListarPecaUseCase buscarTodos,
                          DeletarPecaUseCase deletarPeca) {
        this.criar = criar;
        this.atualizar = atualizar;
        this.buscarPorId = buscarPorId;
        this.buscarTodos = buscarTodos;
        this.deletarPeca = deletarPeca;
    }

    @PostMapping
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<PecaResponseDTO> criar(@RequestBody PecaRequestDTO dto) {
        PecaResponseDTO responseDTO = criar.execute(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<PecaResponseDTO> atualizar(@PathVariable("id") UUID id,
                                                     @RequestBody PecaRequestDTO dto) {
        PecaResponseDTO result = atualizar.execute(id, dto);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('admin') or hasRole('cliente')")
    public ResponseEntity<PecaResponseDTO> buscar(@PathVariable("id") UUID id) {
        PecaResponseDTO responseDTO = buscarPorId.execute(id);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<List<PecaResponseDTO>> listar() {
        List<PecaResponseDTO> responsesDTOs = buscarTodos.execute();
        return ResponseEntity.ok(responsesDTOs);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<Void> deletar(@PathVariable("id") UUID id) {
        deletarPeca.execute(id);
        return ResponseEntity.noContent().build();
    }

}
