package br.com.fiap.techchallenge.sistema_oficina.estoque.api.insumo;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.insumo.InsumoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.insumo.InsumoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/insumos")
public class InsumoController {

    private final CriarInsumoUseCase criar;
    private final AtualizarInsumoUseCase atualizar;
    private final BuscarInsumoPorIdUseCase buscarPorId;
    private final ListarInsumoUseCase buscarTodos;
    private final DeletarInsumoUseCase deletarInsumo;

    public InsumoController(CriarInsumoUseCase criar,
                            AtualizarInsumoUseCase atualizar,
                            BuscarInsumoPorIdUseCase buscarPorId,
                            ListarInsumoUseCase buscarTodos,
                            DeletarInsumoUseCase deletarInsumo){
        this.criar = criar;
        this.atualizar = atualizar;
        this.buscarPorId = buscarPorId;
        this.buscarTodos = buscarTodos;
        this.deletarInsumo = deletarInsumo;
    }

    @PostMapping
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<InsumoResponseDTO> criar(@RequestBody InsumoRequestDTO dto) {
        InsumoResponseDTO responseDTO = criar.execute(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<InsumoResponseDTO> atualizar(@PathVariable("id") UUID id,
                                                     @RequestBody InsumoRequestDTO dto) {
        InsumoResponseDTO result = atualizar.execute(id, dto);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('admin') or hasRole('cliente')")
    public ResponseEntity<InsumoResponseDTO> buscar(@PathVariable("id") UUID id) {
        InsumoResponseDTO responseDTO = buscarPorId.execute(id);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<List<InsumoResponseDTO>> listar() {
        List<InsumoResponseDTO> responsesDTOs = buscarTodos.execute();
        return ResponseEntity.ok(responsesDTOs);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<Void> deletar(@PathVariable("id") UUID id) {
        deletarInsumo.execute(id);
        return ResponseEntity.noContent().build();
    }

}
